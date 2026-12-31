# qvtcli
## 概要
- モデル変換技術のデファクトであるOMG標準[QVT(Query/View/Transformation)](https://www.omg.org/spec/QVT)のCLIです。
- QVTの処理系の一つEclipse QVToをGUIではなくコマンドラインで実行できます。
## ビルド手順
- 必要なjarファイルを入手・格納します。
  - ```qvtcli/builds.txt```にあるjarファイル(バージョンは執筆時点)を入手して```qvtcli/builds```に格納します。
  - ```qvtcli/plugins.txt```にあるjarファイル(バージョンは執筆時点)を入手して```qvtcli/plugins```に格納します。なお、builds.txtにあるjarファイルはすべてplugins.txtに含まれています。
- 大半のjarファイルは[Eclipse Modeling Tools](https://www.eclipse.org/downloads/packages/release/2026-12/r/eclipse-modeling-tools)に同梱されています。
  - emfjson-jacksonはMaven Central Repositoryから入手できます。
  - [Papyrus](https://eclipse.dev/papyrus/index.html) [SysML1.6(Systems Modeling Language)](https://www.omg.org/spec/SysML/1.6)はEclipse Marketplaceから入手できます。
  - Papyrus [MARTE(Modeling and Analysis of Real-Time Embedded systems)](https://www.omg.org/spec/MARTE)はInstall New Softwareで```https://archive.eclipse.org/modeling/mdt/papyrus/updates/releases/neon```から入手できます。
  - OMG標準[ReqIF(Requirements Interchange Format)](https://www.omg.org/spec/ReqIF)はInstall New Softwareで```http://download.eclipse.org/rmf/updates/releases```から入手できます。
  - Papyrus SysML1.6とPapyrus MARTEのjarファイルは、格納するだけでなく```qvtcli/plugins```に展開します。
- 以下のようにすると```qvtocli.jar```が生成されます。
```
cd qvtcli
./build
```
## 使い方
- 入力ファイル(複数可)、変換コード、出力ファイル(複数可)、Papyrus SysMLフォルダ、Papyrus MARTEフォルダを指定して実行してください。
```
java -jar qvtocli.jar /project/a1.uml,/project/a2.uml /project/b.qvto /project/c1.xml,/project/c2.xml /eclipse/dropins/papyrus.sysml /eclipse/dropins/papyrus.marte
```
