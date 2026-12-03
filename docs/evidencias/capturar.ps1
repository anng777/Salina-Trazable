$base = "http://localhost:8090"
$dir = "C:\Users\ANGEL GOMEZ\Documents\SalinaTrazable\docs\evidencias"
New-Item -ItemType Directory -Force -Path $dir | Out-Null

function Bajar($nombre, $url, $metodo = "GET", $cuerpo = $null) {
    $salida = Join-Path $dir "$nombre.json"
    if ($cuerpo) {
        $archivo = Join-Path $env:TEMP "cuerpo_salina.json"
        [System.IO.File]::WriteAllText($archivo, $cuerpo, (New-Object System.Text.UTF8Encoding($false)))
        $codigo = & curl.exe -s -o $salida -w "%{http_code}" -X $metodo -H "Content-Type: application/json" --data-binary "@$archivo" $url
    } else {
        $codigo = & curl.exe -s -o $salida -w "%{http_code}" $url
    }
    Write-Host "$nombre -> HTTP $codigo"
}

Bajar "01_resumen" "$base/api/resumen"
Bajar "02_patrones" "$base/api/patrones"
Bajar "03_lotes" "$base/api/lotes"
Bajar "04_sellos" "$base/api/sellos"
$token = (Get-Content (Join-Path $dir "04_sellos.json") -Raw -Encoding UTF8 | ConvertFrom-Json)[0].token
Write-Host "TOKEN=$token"
Bajar "05_verificacion" "$base/api/verificacion/$token`?canal=WEB_MOVIL"
Bajar "06_cotizacion" "$base/api/pedidos/cotizar" "POST" '{"tipoSello":"GOURMET","cantidad":120,"tipoCliente":"DISTRIBUIDOR"}'
Bajar "07_auditoria" "$base/api/auditoria"
Bajar "08_nuevo_lote" "$base/api/lotes" "POST" '{"pozaId":1,"fechaProduccion":"2026-11-20","cantidadKg":120.75,"tipoSal":"FLOR_DE_SAL","observaciones":"Lote de demostración creado por API"}'
Bajar "09_validacion" "$base/api/lotes" "POST" '{"cantidadKg":0}'
Bajar "10_proceso_completo" "$base/api/trazabilidad/lote-completo" "POST" '{"pozaId":1,"fechaProduccion":"2026-11-18","cantidadKg":150.00,"tipoSal":"FLOR_DE_SAL","humedadPorcentaje":1.10,"impurezasPorcentaje":0.25,"nivel":"A","entidadCertificadora":"INDECOPI","fechaVencimiento":"2027-12-31","puntaje":96.0,"pesoGramos":250}'
Bajar "11_notificaciones" "$base/api/notificaciones"
Bajar "12_metricas_eventos" "$base/api/metricas-eventos"


