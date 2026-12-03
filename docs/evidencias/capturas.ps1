$edge = 'C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe'
$dir = 'C:\Users\ANGEL GOMEZ\Documents\SalinaTrazable\docs\evidencias'
$token = (Get-Content (Join-Path $dir '04_sellos.json') | ConvertFrom-Json)[0].token

function Captura($archivo, $url, $ancho = 1500, $alto = 1120, $espera = 9000) {
    $out = Join-Path $dir $archivo
    if (Test-Path $out) { Remove-Item $out -Force }
    & $edge --headless=new --disable-gpu --no-sandbox --hide-scrollbars `
        --user-data-dir="$env:TEMP\edge-ss" --window-size=$ancho,$alto `
        --virtual-time-budget=$espera --screenshot=$out $url 2>$null | Out-Null
    Start-Sleep -Seconds 1
    if (Test-Path $out) {
        Write-Host "OK $archivo $((Get-Item $out).Length) bytes"
    } else {
        Write-Host "FALLO $archivo"
    }
}

Captura 'swagger_ui.png' 'http://localhost:8090/swagger-ui/index.html' 1500 1120 12000
Captura 'swagger_verificacion.png' 'http://localhost:8090/swagger-ui/index.html#/Verificacion' 1500 1120 12000
Captura 'json_verificacion.png' "http://localhost:8090/api/verificacion/$token`?canal=WEB_MOVIL" 1200 900 4000
Captura 'json_patrones.png' 'http://localhost:8090/api/patrones' 1200 1000 4000
Captura 'json_resumen.png' 'http://localhost:8090/api/resumen' 1200 900 4000
Captura 'json_cotizacion.png' 'http://localhost:8090/v3/api-docs' 1200 1000 6000
