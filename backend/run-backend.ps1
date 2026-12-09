
$ErrorActionPreference = "Stop"

$mavenVersion = "3.9.9"

$projectDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$toolsDir = Join-Path $projectDir ".tools"
$mavenFolder = Join-Path $toolsDir "apache-maven-$mavenVersion"
$mavenCommand = Join-Path $mavenFolder "bin\mvn.cmd"

if (-not (Test-Path $mavenCommand)) {
    Write-Host "Downloading Maven..." -ForegroundColor Yellow

    New-Item -ItemType Directory -Force -Path $toolsDir | Out-Null

    $zipFile = Join-Path $toolsDir "maven.zip"

    $downloadUrl = "https://archive.apache.org/dist/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"

    Invoke-WebRequest -Uri $downloadUrl -OutFile $zipFile

    Write-Host "Extracting Maven..." -ForegroundColor Yellow

    Expand-Archive -Path $zipFile -DestinationPath $toolsDir -Force

    Remove-Item $zipFile

    Write-Host "Maven downloaded successfully!" -ForegroundColor Green
}

Set-Location $projectDir

Write-Host "Starting OPD Backend..." -ForegroundColor Green

& $mavenCommand @args

exit $LASTEXITCODE
