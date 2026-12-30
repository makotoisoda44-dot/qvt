# ソースファイルをコンパイル
$CP=$(foreach ($jar in $(ls -Name -File builds)){echo ./builds/$jar}) -join ';'
javac -cp $CP QVToCLI.java

# クラスファイルをアーカイブ
# リダイレクトのエンコーディングをASCIIからShift_JIS(default)に変更
$PSDefaultParameterValues['*:Encoding'] = 'default'
echo "Main-Class: QVToCLI" > QVToCLI.MF
echo "Class-Path: " >> QVToCLI.MF
foreach ($jar in $(ls -Name -File plugins)){echo " plugins/$jar " >> QVToCLI.MF}
jar cfm qvtocli.jar QVToCLI.MF QVToCLI.class

# 不要なファイルを削除
rm QVToCLI.class
rm QVToCLI.MF
