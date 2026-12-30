# qvtcli
## 概要
- モデル変換技術のデファクトであるOMG標準[QVT(Query/View/Transformation)](https://www.omg.org/spec/QVT)のCLIです。
- QVTの処理系の一つEclipse QVToをGUIではなくコマンドラインで実行できます。
## ビルド手順
- Eclipse Modeling Toolsをインストールします。
- 以下のようにすると```qvtocli.jar```が生成されます。(ECLIPSE_INSTALL_PATHは例えば```/usr/local/eclipse```)
```
cd builds
./build ECLIPSE_INSTALL_PATH
cd ..
cd plugins
./build ECLIPSE_INSTALL_PATH
cd ..
./build
```
