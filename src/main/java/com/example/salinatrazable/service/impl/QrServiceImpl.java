package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.exception.ReglaNegocioException;
import com.example.salinatrazable.service.QrService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/**
 * Implementacion del servicio de QR usando la libreria ZXing.
 *
 * <p>Se eligio el nivel de correccion de errores <b>M</b>: tolera hasta un 15 % de la imagen
 * danada, lo habitual para etiquetas de producto que pueden ensuciarse o rayarse.</p>
 */
@Service
public class QrServiceImpl implements QrService {

    /** Nivel de correccion de errores del QR. */
    private static final ErrorCorrectionLevel CORRECCION = ErrorCorrectionLevel.M;

    /** Margen blanco alrededor del QR, en modulos. */
    private static final int MARGEN = 2;

    /** Tamano minimo aceptado para la imagen. */
    private static final int LADO_MINIMO = 80;

    @Override
    public byte[] generarPng(final String contenido, final int lado) {
        if (contenido == null || contenido.isBlank()) {
            throw new ReglaNegocioException("No se puede generar un QR sin contenido");
        }
        int tamano = Math.max(LADO_MINIMO, lado);
        try {
            Map<EncodeHintType, Object> pistas = Map.of(
                    EncodeHintType.CHARACTER_SET, "UTF-8",
                    EncodeHintType.ERROR_CORRECTION, CORRECCION,
                    EncodeHintType.MARGIN, MARGEN);
            BitMatrix matriz = new QRCodeWriter().encode(contenido, BarcodeFormat.QR_CODE, tamano,
                    tamano, pistas);
            ByteArrayOutputStream salida = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(matriz, "PNG", salida);
            return salida.toByteArray();
        } catch (WriterException | IOException excepcion) {
            throw new ReglaNegocioException("No se pudo generar la imagen del QR: "
                    + excepcion.getMessage());
        }
    }
}
