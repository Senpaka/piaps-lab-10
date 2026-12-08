param(
    [string] $JavaBin = '',
    [switch] $Demo
)

$ErrorActionPreference = 'Stop'
if (!$JavaBin) {
    $portableJdk = Get-ChildItem (Join-Path $PSScriptRoot '.lab-tools') -Directory -Filter 'jdk-*' -ErrorAction SilentlyContinue |
        Sort-Object Name -Descending | Select-Object -First 1
    if ($portableJdk) { $JavaBin = Join-Path $portableJdk.FullName 'bin' }
}
$compiler = if ($JavaBin) { Join-Path $JavaBin 'javac.exe' } else { 'javac' }
$java = if ($JavaBin) { Join-Path $JavaBin 'java.exe' } else { 'java' }
$build = Join-Path $PSScriptRoot 'build'
$source = @(Get-ChildItem (Join-Path $PSScriptRoot 'src/university') -Filter '*.java' |
    ForEach-Object FullName)
New-Item $build -ItemType Directory -Force | Out-Null

Write-Host '> javac --release 21 -encoding UTF-8 -parameters -Xlint:all -d build src/university/*.java'
& $compiler --release 21 -encoding UTF-8 -parameters -Xlint:all -d $build @source
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
Write-Host 'Compilation successful.'

Write-Host '> java -cp build university.UniversityConsole'
if ($Demo) {
    Get-Content -LiteralPath (Join-Path $PSScriptRoot 'demo/input.txt') | & $java -cp $build university.UniversityConsole
} else {
    & $java -cp $build university.UniversityConsole
}
exit $LASTEXITCODE
