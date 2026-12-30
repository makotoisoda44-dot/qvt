# qvtcli
## 概要
- モデル変換技術のデファクトであるOMG標準[QVT(Query/View/Transformation)](https://www.omg.org/spec/QVT)のCLIです。
- QVTの処理系の一つEclipse QVToをGUIではなくコマンドラインで実行できます。
## ビルド手順
- 必要なjarファイルを入手・格納します。
  - qvtcli/builds.txtにあるjarファイルを入手してqvtcli/buildsに格納します。
  - qvtcli/plugins.txtにあるjarファイルを入手してqvtcli/pluginsに格納します。なお、builds.txtにあるjarファイルはすべてplugins.txtに含まれています。
  - 大半のjarファイルはEclipse Modeling Toolsに同梱されています。
  - Papyrus SysML1.6はEclipse Marketplaceから入手できます。
  - Papyrus MarteはInstall New Softwareで```https://archive.eclipse.org/modeling/mdt/papyrus/updates/releases/neon```から入手できます。
  - OMG ReqIFはInstall New Softwareで```http://download.eclipse.org/rmf/updates/releases```から入手できます。
- Papyrus SysML1.6とPapyrus Marteのjarファイルをqvtcli/pluginsに展開します。
- 以下のようにすると```qvtocli.jar```が生成されます。
```
cd qvtcli
./build
```
