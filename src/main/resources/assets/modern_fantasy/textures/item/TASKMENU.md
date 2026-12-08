# Modern and Fantasy - Team Development Tasks

> **本書の目的：** Modern and Fantasyの開発担当者が、実装対象・担当範囲・必要な仕様を確認できるようにする。
>
> **仕様の優先順位：** 本書に記載された共通仕様を優先する。未確定の項目は、プロジェクト責任者の確認後に実装する。

---

# 1. プロジェクト概要

Modern and Fantasyは、Minecraft Forge 1.20.1向けの魔法工学・産業・戦闘・探索を扱う大型MODです。

## 1.1 開発環境

| 項目 | 仕様 |
|---|---|
| Minecraft | 1.20.1 |
| Mod Loader | Minecraft Forge |
| Java | Java 17 |
| 対応言語 | Java / Kotlin |
| Mod ID | `modern_fantasy` |
| Main Package | `aaaminecraft.modern_fantasy` |
| ビルド | Gradle |
| データ生成 | DataGen |

JavaとKotlinはどちらを使用しても構いません。

ただし、同じ機能を持つクラスをJava用・Kotlin用に二重実装することは禁止します。パッケージ体系も言語によって分割しません。

## 1.2 開発の基本方針

| 項目 | ルール |
|---|---|
| 実装対象 | Modern and Fantasy本体に追加する機能 |
| 設計 | 既存の共通システムを優先して利用する |
| 再利用性 | 同じ処理を複数のクラスに重複実装しない |
| 拡張性 | 将来的な機能追加を想定する |
| 命名 | `modern_fantasy` のMod IDに準拠する |
| パッケージ | `aaaminecraft.modern_fantasy` 以下に配置する |
| データ | 可能な限りDataGenを利用する |
| レシピ | 共通RecipeType方式を利用する |
| マルチブロック | 共通基盤を利用し、機械固有の構造定義を分離する |

## 1.3 実装チェックの意味

各一覧には実装状況を確認するためのチェック欄を設けています。

- [ ] 未実装
- [x] 実装完了

実装が完了したら、担当者がチェックを付けてください。

仕様が未確定の項目は、実装前に確認してください。

---

# 2. 開発共通仕様

## 2.1 マルチブロック機械の基本構成

Modern and Fantasyの機械は、原則としてマルチブロック方式で実装します。

共通基盤で扱うブロックは次のとおりです。

| ブロック | 役割 |
|---|---|
| Controller | 機械全体の制御・処理 |
| Input Bus | アイテム入力 |
| Output Bus | アイテム出力 |
| Energy Hatch | エネルギーの入出力 |
| Fluid Hatch | 液体の入出力 |
| Casing | 機械構造の外装・構成部品 |
| Maintenance Hatch | メンテナンス |
| Exhaust Hatch | 排気 |
| Muffler | 排気・排出物の処理 |
| Control Hatch | 機械の制御・設定 |
| Optical Hatch | 光学系の接続・制御 |

Maintenance Hatch以降は、機械ごとに必要性を判断します。

すべての機械に全種類を設置するわけではありません。

## 2.2 マルチブロックの共通仕様

| 項目 | 採用方式 |
|---|---|
| 構造定義 | JSON |
| レシピ | 共通RecipeType |
| 機械処理 | 機械固有の処理を実装 |
| 入出力 | 共通基盤を利用 |
| 構造判定 | 共通基盤を利用 |
| データ生成 | DataGenを利用 |

機械を追加するときは、共通基盤を利用し、構造定義・処理内容・必要な入出力だけを機械ごとに実装します。

### 機械実装時のルール

- 機械固有の処理を共通基盤に直接埋め込まない。
- 入出力処理を独自に再実装しない。
- 構造定義をJava/Kotlinコードに大量記述せず、JSON方式を利用する。
- 処理時間、消費エネルギー、生産量などは、未確定のものを独断で決めない。
- 発電・輸送・蓄電など、レシピを使わない機械は専用の動作処理を利用する。
- 既存MODや現実の機械を参考にしてよいが、Modern and Fantasyの仕様に合わせる。

## 2.3 BlockEntityの使用基準

BlockEntityは、ブロックごとに状態やデータを保持する必要がある場合に使用します。

| 判定 | 意味 |
|---|---|
| 必須 | 動作やデータ保存に必要 |
| 使用可能 | 将来の機能追加などに応じて使用できる |
| 不要 | 通常のBlockで実装できる |

例えば、機械のControllerやエネルギー接続ブロックは、状態や接続情報を管理するためBlockEntityが必要です。

一方、通常の機械ケーシングのように、見た目とブロック状態だけで成立するものは基本的に不要です。

---

# 3. 機械ブロックの実装担当

MechanicalCrafterはプロジェクト責任者が担当するため、以下の一覧には含めません。

すべての機械について、共通マルチブロック基盤を利用することを前提とします。

## 3.1 機械一覧

| ID | 日本語名 | 概要 | BlockEntity | ブロック単位の仕様 | 実装 |
|---|---|---|---|---|---|
| MF-M001 | 粉砕加工機 | 鉱石や素材を粉末・破砕物に加工する | 必須 | Controllerとして動作。投入物を粉砕し、生成物を出力する。 | [ ] |
| MF-M002 | 圧縮機 | 粉末や素材を圧縮して成形する | 必須 | 圧力を利用して素材を圧縮する。 | [ ] |
| MF-M003 | 押出成形機 | 金属などを金型に通して棒・管・形材に加工する | 必須 | 金型に応じた形状の製品を生成する。 | [ ] |
| MF-M004 | 鍛造機 | 素材に圧力や衝撃を加えて加工する | 必須 | 金属素材などを変形・成形する。 | [ ] |
| MF-M005 | 鋳造機 | 溶かした素材を型に流し込んで成形する | 必須 | 溶融素材と鋳型を使用して製品を生成する。 | [ ] |
| MF-M006 | アーク炉 | 電気アークを利用して素材を高温処理する | 必須 | 高温処理と溶解を行う。排出物がある場合は対応する。 | [ ] |
| MF-M007 | 誘導加熱炉 | 電磁誘導によって素材を加熱する | 必須 | 電気エネルギーを利用して素材を加熱する。 | [ ] |
| MF-M008 | 合金製造炉 | 複数の金属素材を混ぜて合金を製造する | 必須 | 複数素材を加熱・混合して合金を生成する。 | [ ] |
| MF-M009 | 焼結炉 | 粉末素材を加熱して固める | 必須 | 粉末を溶かし切らずに結合・成形する。 | [ ] |
| MF-M010 | 混合機 | 複数の素材や液体を混合する | 必須 | アイテム・液体などを指定された条件で混合する。 | [ ] |
| MF-M011 | 化学反応室 | 化学反応によって物質を生成する | 必須 | 温度・圧力・触媒などの条件を利用する。 | [ ] |
| MF-M012 | 蒸留塔 | 混合液体を成分ごとに分離する | 必須 | 液体や気体を複数の出力に分離する。 | [ ] |
| MF-M013 | 遠心分離機 | 回転によって物質を分離する | 必須 | 密度などの違いを利用して物質を分離する。 | [ ] |
| MF-M014 | 電解槽 | 電気分解によって物質を分解する | 必須 | 電気エネルギーと液体を利用して物質を分解する。 | [ ] |
| MF-M015 | 結晶生成機 | 溶液から結晶を生成する | 必須 | 溶液から指定された結晶素材を生成する。 | [ ] |
| MF-M016 | 抽出機 | 素材から特定の成分を取り出す | 必須 | 溶媒などを利用して目的の成分を抽出する。 | [ ] |
| MF-M017 | 発電機 | 燃料や入力エネルギーから電気エネルギーを生成する | 必須 | 発電方式に応じてエネルギーを生成・供給する。 | [ ] |
| MF-M018 | ディーゼルエンジン | 燃料を利用して回転動力を生成する | 必須 | 燃料を消費して動力を生成する。必要に応じて排気を扱う。 | [ ] |
| MF-M019 | 電動モーター | 電気エネルギーを回転動力に変換する | 必須 | 電気エネルギーを受け取り、動力を出力する。 | [ ] |
| MF-M020 | 核分裂炉 | 核燃料を利用してエネルギーを生成する | 必須 | 燃料・出力・熱などを管理する。詳細な炉の仕組みは別途設計する。 | [ ] |
| MF-M021 | 核融合炉 | 核融合反応によってエネルギーを生成する | 必須 | 反応条件とエネルギー出力を管理する。詳細は別途設計する。 | [ ] |
| MF-M022 | エネルギー貯蔵装置 | エネルギーを蓄積・放出する | 必須 | エネルギー量・容量・入出力を管理する。 | [ ] |
| MF-M023 | 粒子加速器 | 粒子を加速して高度な物質処理・研究を行う | 必須 | 粒子加速・照射・生成処理を管理する。 | [ ] |
| MF-M024 | 精密組立機 | 複数の部品を組み合わせて複雑な製品を作る | 必須 | 部品の種類・数量・組立条件を管理する。 | [ ] |
| MF-M025 | パイプ | 液体などを輸送する | 条件付き | 接続方向・輸送量・流体の種類などを管理する。単純な接続ブロックはBlockEntity不要でもよい。 | [ ] |
| MF-M026 | ポンプ | 液体を移動させる | 必須 | 入力側から液体を取得し、出力側へ輸送する。 | [ ] |
| MF-M027 | コンベア | アイテムを輸送する | 条件付き | アイテムの搬送方向・速度・接続状態を管理する。 | [ ] |
| MF-M028 | 貯蔵タンク | 液体を大量に保存する | 必須 | 容量・液体の種類・入出力状態を管理する。 | [ ] |

※上記IDは機械管理用の仮割り当てです。既存の登録済みIDと照合してから正式登録してください。

## 3.2 機械担当者の作業範囲

担当する機械について、次の作業を行ってください。

1. 機械ブロックの登録
2. Controllerの実装
3. 必要な入出力ブロックの選定
4. マルチブロック構造のJSON定義
5. 機械固有の処理ロジック
6. レシピまたは動作条件の定義
7. 必要なGUI・状態表示
8. テクスチャ・モデルの作成または準備
9. DataGen対応
10. 動作確認

---

# 4. 共通ブロック・設備の実装担当

機械本体以外に、産業・エネルギー・魔法工学を構成する共通ブロックを実装します。

以下は共通基盤として必要になるブロックです。

## 4.1 機械共通ブロック

| 日本語名 | 概要 | BlockEntity | ブロック単位の仕様 | 実装 |
|---|---|---|---|---|
| 機械コントローラー | マルチブロック機械全体を制御する | 必須 | 機械ID、稼働状態、レシピ進行状況、構造認証状態を管理する。 | [ ] |
| 機械ケーシング | マルチブロックの外装・構成部品 | 不要 | 構造を構成する基本ブロック。機械ごとに必要な種類を定義できるようにする。 | [ ] |
| 強化ケーシング | 高性能機械の構造部品 | 不要 | 通常ケーシングより高度な機械構造に使用する。具体的な種類は別途定義する。 | [ ] |
| Input Bus | アイテムを機械へ投入する | 必須 | アイテムを受け取り、接続先Controllerへ入力する。 | [ ] |
| Output Bus | 機械からアイテムを取り出す | 必須 | 処理結果を保持し、外部へ排出する。 | [ ] |
| Energy Hatch | エネルギーを入出力する | 必須 | エネルギーネットワークへ接続し、受電・送電を行う。 | [ ] |
| Fluid Hatch | 液体を入出力する | 必須 | 液体の受け入れ・排出・容量管理を行う。 | [ ] |
| Maintenance Hatch | 機械の保守を行う | 必須 | 機械の保守状態や修理条件を管理する。 | [ ] |
| Exhaust Hatch | 排気を排出する | 必須 | 機械から発生した排気を外部へ送る。 | [ ] |
| Muffler | 排気や排出物を処理する | 必須 | 排気の処理・変換・排出を管理する。 | [ ] |
| Control Hatch | 機械の設定を変更する | 必須 | 接続先機械の設定・動作モードなどを管理する。 | [ ] |
| Optical Hatch | 光学系の接続を行う | 必須 | 光学機器・光学ネットワークとの接続や制御を行う。 | [ ] |

## 4.2 エネルギー関連ブロック

| 日本語名 | 概要 | BlockEntity | ブロック単位の仕様 | 実装 |
|---|---|---|---|---|
| 電気ケーブル | 電気エネルギーを輸送する | 必須 | 接続点を持ち、電気エネルギーネットワークに参加する。 | [ ] |
| 魔術エネルギー輸送管 | 魔術エネルギーを輸送する | 必須 | 魔術エネルギーの接続・輸送を行う。電気系とは別の性質を持つ。 | [ ] |
| エネルギー変換器 | エネルギーの種類や電圧階級を変換する | 必須 | 入力と出力の種類・変換条件を管理する。 | [ ] |
| エネルギー分配器 | エネルギーを複数の接続先へ分配する | 必須 | 出力先と分配条件を管理する。 | [ ] |
| エネルギー接続端子 | 外部設備とのエネルギー接続を行う | 条件付き | 接続位置や接続可能なエネルギー種別を定義する。 | [ ] |

※エネルギー関連ブロックは、既存のエネルギーネットワーク基盤を利用してください。ネットワーク処理を各ブロックに重複実装しないでください。

## 4.3 流体・輸送関連ブロック

| 日本語名 | 概要 | BlockEntity | ブロック単位の仕様 | 実装 |
|---|---|---|---|---|
| 流体パイプ | 液体を輸送する | 条件付き | 接続方向・流体の種類・輸送条件を管理する。単純な接続形状なら不要。 | [ ] |
| 高圧流体パイプ | 高圧流体を輸送する | 条件付き | 通常パイプとは異なる圧力条件を扱う。 | [ ] |
| ポンプ | 液体を移動させる | 必須 | エネルギーを利用して流体を輸送する。 | [ ] |
| コンベア | アイテムを搬送する | 条件付き | アイテムの搬送方向・速度・接続状態を管理する。 | [ ] |
| アイテム分配器 | アイテムを複数の経路へ分配する | 必須 | 分配先・条件・優先順位を管理する。 | [ ] |
| アイテム収集器 | アイテムを集めて輸送先へ送る | 必須 | 周囲または接続先からアイテムを取得する。 | [ ] |
| 貯蔵タンク | 液体を大量に保存する | 必須 | 液体の種類・容量・入出力を管理する。 | [ ] |

## 4.4 その他の共通設備

| 日本語名 | 概要 | BlockEntity | ブロック単位の仕様 | 実装 |
|---|---|---|---|---|
| 機械制御端末 | 機械の状態や設定を確認する | 必須 | 対象機械の状態表示・設定変更を行う。 | [ ] |
| 機械監視装置 | 機械の稼働状況を監視する | 必須 | 接続先の稼働状態やエラーを表示する。 | [ ] |
| 工業用照明 | 工場内を照らす | 不要 | 通常の照明ブロックとして動作する。 | [ ] |
| 工業用装飾ブロック | 工場の建築・装飾に使用する | 不要 | 見た目を中心としたブロック。 | [ ] |

※上記のうち、装飾・監視設備などは実装優先度を別途決定してください。

---

# 5. MF-IPM / エターナル化システム

## 5.1 基本定義

MF-IPMは、既存のマルチブロック機械を魔法工学機械へ進化させるシステムです。

この技術を**エターナル化**と呼びます。

エターナル化とは、既存のマルチブロック機械の外周に専用設備を建設し、元の機械と一体の構造として認識させることで、大規模安定生産工場へ改造する技術です。

単なる速度強化ではなく、機械そのものの生産能力・生産規格・製品の種類を変化させます。

## 5.2 エターナル化による変化

| 項目 | 変化 |
|---|---|
| 生産量 | 大幅に増加 |
| 生産時間 | 大幅に短縮 |
| 資源消費量 | 増加 |
| エネルギー使用量 | 増加 |
| 生産規格 | 魔法工学生産ライン規格を取得 |
| 製品 | 魔術内蔵製品を生産可能になる |
| 生産規模 | 大規模・安定生産に対応する |

エターナル化は生産能力を大きく引き上げる代わりに、資源とエネルギーの消費も増加します。

## 5.3 エターナル化の構造仕様

| 項目 | 仕様 |
|---|---|
| 対象 | エターナル化に対応したマルチブロック機械 |
| 配置 | 元の機械の外周部 |
| 構造 | 元の機械と外周設備を一体のマルチブロックとして認識 |
| 設備数 | 1機械につき1設備 |
| 効果の重複 | なし |
| 構造定義 | JSON |
| 判定 | 共通構造検証システムを利用 |

外周設備を単純に近くへ置くだけでは有効になりません。

元の機械と外周設備が、指定された一体構造として完成している必要があります。

## 5.4 エターナル化関連ブロック

| 日本語名 | 概要 | BlockEntity | ブロック単位の仕様 | 実装 |
|---|---|---|---|---|
| エターナルコントローラー | エターナル化構造全体を管理する | 必須 | 基本機械と外周設備を統合して認証し、エターナル化状態を管理する。 | [ ] |
| エターナルケーシング | エターナル化構造の外装 | 不要 | 外周構造を形成する基本ブロック。 | [ ] |
| エターナル接続部 | 基本機械と外周設備の接続部分 | 必須 | 基本機械との接続位置・認証状態を管理する。 | [ ] |
| エターナル動力装置 | エターナル化設備へのエネルギー供給 | 必須 | エターナル化に必要なエネルギーを受け取り、構造全体へ供給する。 | [ ] |
| エターナル制御装置 | 生産能力や動作条件を管理する | 必須 | エターナル化された機械の生産条件・動作状態を管理する。 | [ ] |
| エターナル補助装置 | 生産能力を支える補助設備 | 必須 | 対象機械のエターナル化定義に応じた機能を提供する。 | [ ] |
| エターナル安定化装置 | 大規模生産の安定性を維持する | 必須 | 生産ラインの安定化条件を管理する。 | [ ] |

※各ブロックの最終的な必要数・配置・性能は、機械ごとのエターナル化構造定義で決定します。

## 5.5 エターナル化の実装ルール

- 1機械につきエターナル化設備は1つ。
- 同じ効果を複数接続して重ねる仕組みにはしない。
- 機械ごとにエターナル化後の生産能力を定義する。
- エターナル化前の機械性能は維持する。
- エターナル化による追加コストを管理する。
- 魔法工学生産規格に対応したレシピを扱えるようにする。
- 魔術内蔵製品の生産には、必要な魔術技術・素材・条件も要求する。

## 5.6 魔法工学の技術体系

魔法工学には、二つの技術的アプローチがあります。

| アプローチ | 概要 |
|---|---|
| 科学的アプローチ | 工業技術・生産設備・エネルギー制御などを発展させる |
| 魔術的アプローチ | 魔術現象・魔術機構・魔術そのものの応用技術を発展させる |

エターナル化は科学的アプローチにおける基本的な設備技術です。

一方、魔術的アプローチは別の技術体系として研究・開発します。

両方を発展させることで、魔法工学全体の技術体系が進歩します。

---

# 6. アイテムの実装担当

アイテムは素材・加工品・燃料・機械部品・魔法工学素材などに分類します。

## 6.1 アイテム一覧

| 日本語名・分類 | 概要・用途 | 実装単位 | BlockEntity | 実装 |
|---|---|---|---|---|
| 工業用素材 | 機械加工やクラフトの原料 | Item | 不要 | [ ] |
| 金属素材 | 金属加工・機械製作に使用 | Item | 不要 | [ ] |
| 金属粉末 | 粉砕・加工後の金属素材 | Item | 不要 | [ ] |
| 金属板 | 圧延・圧縮などで作る板材 | Item | 不要 | [ ] |
| 金属棒 | 押出成形などで作る棒状素材 | Item | 不要 | [ ] |
| 金属パイプ部品 | 機械や輸送設備の製作に使用 | Item | 不要 | [ ] |
| 合金素材 | 複数金属を混合して作る素材 | Item | 不要 | [ ] |
| 焼結素材 | 粉末を焼結して作る素材 | Item | 不要 | [ ] |
| 化学加工品 | 化学反応で生成する素材 | Item | 不要 | [ ] |
| 結晶素材 | 結晶生成機などで作る素材 | Item | 不要 | [ ] |
| 燃料 | 発電機・エンジンなどに供給する | Item | 不要 | [ ] |
| 機械部品 | 機械・設備の製作に使用 | Item | 不要 | [ ] |
| 電子部品 | 電気・制御機器の製作に使用 | Item | 不要 | [ ] |
| 精密部品 | 高度な機械・研究設備に使用 | Item | 不要 | [ ] |
| マイクロ燃料棒 | 燃料関連の部品・素材 | Item | 不要 | [ ] |
| 魔法工学素材 | 魔法工学機械・製品の製作に使用 | Item | 不要 | [ ] |
| マジカニウム関連素材 | Maを利用した魔法工学・魔術関連素材 | Item | 不要 | [ ] |
| 魔術触媒 | 魔術的な処理や製品の製造に使用 | Item | 不要 | [ ] |
| 魔術内蔵部品 | 魔術機能を製品へ組み込むための部品 | Item | 不要 | [ ] |
| エターナル化部品 | エターナル化設備の製作に使用 | Item | 不要 | [ ] |
| エターナル化制御部品 | エターナル化設備の制御に使用 | Item | 不要 | [ ] |

※上記は必要なアイテム分類です。個々のアイテムID・素材段階・レシピは別途決定します。

## 6.2 アイテム担当者の作業範囲

1. アイテムの登録
2. アイテム名・翻訳の登録
3. テクスチャの作成
4. 必要なクリエイティブタブへの登録
5. 必要に応じたレシピの追加
6. 使用する機械・ブロックとの連携確認
7. DataGen対応

### 注意事項

マジカニウム（Ma）は世界観上の設定が存在しますが、具体的なアイテムID・アイテム形態・加工段階などは別途決定が必要です。

未決定の素材を独断で追加するのではなく、まず素材案を作成し、プロジェクト側で確認してから実装してください。

---

# 7. エンティティの実装担当

現時点では、具体的なエンティティの種類・能力・行動仕様は確定していません。

そのため、エンティティ担当者には、まず実装基盤の調査・試作と追加候補の提案を担当してもらいます。

## 7.1 エンティティ一覧

| 日本語名 | 概要 | 実装単位 | BlockEntity | 実装 |
|---|---|---|---|---|
| エンティティ共通基盤 | Entity登録・管理の共通機能 | Entity / EntityType | 対象外 | [ ] |
| 生物エンティティ | 動物・生物などの存在 | Entity | 対象外 | [ ] |
| 敵対エンティティ | プレイヤーなどに敵対する存在 | Mob | 対象外 | [ ] |
| 中立エンティティ | 条件によって敵対・友好が変わる存在 | Mob | 対象外 | [ ] |
| 友好エンティティ | プレイヤーに協力する存在 | Mob | 対象外 | [ ] |
| 乗り物エンティティ | 移動・輸送に使用する存在 | Entity | 対象外 | [ ] |
| 投射物エンティティ | 投げる・発射する物体 | Projectile | 対象外 | [ ] |
| 特殊エンティティ | 独自の機能を持つ存在 | Entity | 対象外 | [ ] |

※エンティティの具体的な種類や数は未確定です。上記は実装基盤・分類の候補です。

## 7.2 エンティティ担当者の作業範囲

1. EntityTypeの登録方法を調査
2. Entityの基本クラスを実装
3. 属性・AI・移動処理の試作
4. モデル・テクスチャの作成または準備
5. スポーン方法の実装
6. 動作確認

具体的なMobや動物などの種類は、プロジェクト側で承認されるまでは確定事項として扱いません。

---

# 8. GUI・表示機能の実装担当

機械や設備の状態を確認・操作するためのGUIを実装します。

| 日本語名 | 概要 | 実装単位 | BlockEntity | 実装 |
|---|---|---|---|---|
| 機械GUI | 機械の稼働状態や処理状況を表示する | Screen / Menu | 対象機械に依存 | [ ] |
| 機械レシピ表示 | 使用可能なレシピを確認する | Screen / Menu | 対象機械に依存 | [ ] |
| エネルギー表示 | エネルギー量・供給状態を表示する | GUI Component | 対象機械に依存 | [ ] |
| 流体表示 | 液体の種類・容量を表示する | GUI Component | 対象機械に依存 | [ ] |
| エターナル化状態表示 | エターナル化の成立状態を表示する | Screen / Menu | エターナルコントローラーに依存 | [ ] |
| エターナル化管理GUI | エターナル化設備の状態や生産情報を表示する | Screen / Menu | エターナルコントローラーに依存 | [ ] |

GUIは共通コンポーネントを利用し、機械ごとに同じ表示処理を重複実装しないでください。

---

# 9. DataGen・リソースの実装担当

可能な限りDataGenを利用して、JSONなどのリソースを管理します。

## 9.1 DataGen対象

| 対象 | 生成内容 | 実装 |
|---|---|---|
| ブロックモデル | BlockState・Block Model | [ ] |
| アイテムモデル | Item Model | [ ] |
| 翻訳 | 日本語・英語 | [ ] |
| レシピ | Recipe JSON | [ ] |
| ルートテーブル | Loot Table | [ ] |
| タグ | Block / Item Tags | [ ] |
| サウンド | Sound定義 | [ ] |
| 構造定義 | マルチブロック構造JSON | [ ] |

DataGenはリソース生成に使用します。機械の処理ロジックやBlockEntityそのものを生成するものではありません。

## 9.2 リソース制作

| 対象 | 作業内容 | 実装 |
|---|---|---|
| ブロックテクスチャ | ブロックの画像を作成 | [ ] |
| アイテムテクスチャ | アイテムの画像を作成 | [ ] |
| ブロックモデル | ブロックの形状を作成 | [ ] |
| エンティティモデル | Entityの形状を作成 | [ ] |
| アニメーション | 必要な動作アニメーションを作成 | [ ] |
| GUI素材 | GUIの背景・アイコンなどを作成 | [ ] |
| サウンド | 機械音・効果音などを作成 | [ ] |

---

# 10. 担当者が提出する成果物

担当した機能について、最低限次の成果物を提出してください。

| 成果物 | 内容 |
|---|---|
| ソースコード | JavaまたはKotlinによる実装 |
| リソース | テクスチャ・モデル・JSONなど |
| 翻訳 | 日本語・英語の表示名 |
| DataGen | 必要なデータ生成処理 |
| 動作確認 | Minecraft内での動作確認 |
| 実装説明 | 何を実装したか、どう動くか |
| 未解決事項 | 未実装・不具合・仕様上の問題 |

## 10.1 実装完了チェック

次の条件を満たしたら、担当機能の実装完了とします。

- [ ] ビルドが成功する
- [ ] Minecraft内で正常に登録される
- [ ] 想定した動作をする
- [ ] テクスチャ・モデルが正常に表示される
- [ ] 翻訳が登録されている
- [ ] 必要なDataGenが実装されている
- [ ] 既存機能に悪影響を与えない
- [ ] 実装内容を説明できる

---

# 11. 作業開始の手順

作業は次の順番で進めてください。

1. 担当したい実装対象を決める。
2. 既存コード・共通基盤を確認する。
3. 仕様が確定していない部分を整理する。
4. 必要な仕様をプロジェクト責任者に確認する。
5. 実装する。
6. ビルド・動作確認を行う。
7. 完成したものを提出する。

仕様が決まっていない部分を独断で実装しないでください。

不明点があれば、実装を進める前に確認してください。

---

# 12. 現時点の担当範囲

| 担当 | 作業 |
|---|---|
| プロジェクト責任者 | MechanicalCrafterの設計・実装、共通基盤の管理、仕様決定、統合 |
| メンバー | 機械ブロック、通常ブロック、アイテム、エンティティ、GUI、リソースなどの実装 |
| 全開発者 | ビルド確認、動作確認、実装内容の共有 |

MechanicalCrafterはプロジェクト責任者が担当します。

ほかのメンバーは、上記の機械・ブロック・アイテム・エンティティなどを中心に担当してください。

---

# English

# Modern and Fantasy - Team Development Tasks

## 1. Project Overview

Modern and Fantasy is a large-scale Minecraft Forge 1.20.1 mod focused on magical engineering, industry, combat, and exploration.

### Development Environment

| Item | Specification |
|---|---|
| Minecraft | 1.20.1 |
| Mod Loader | Minecraft Forge |
| Java | Java 17 |
| Supported Languages | Java / Kotlin |
| Mod ID | `modern_fantasy` |
| Main Package | `aaaminecraft.modern_fantasy` |
| Build System | Gradle |
| Data Generation | DataGen |

Developers may choose either Java or Kotlin. Do not implement the same functionality twice in separate Java and Kotlin classes. Both languages share the same package structure.

## 2. Common Development Rules

| Item | Rule |
|---|---|
| Implementation Target | Features for Modern and Fantasy |
| Architecture | Prefer existing shared systems |
| Reusability | Avoid duplicate implementations |
| Extensibility | Design for future expansion |
| Naming | Follow the `modern_fantasy` Mod ID |
| Packages | Place classes under `aaaminecraft.modern_fantasy` |
| Data | Use DataGen whenever practical |
| Recipes | Use the shared RecipeType approach |
| Multiblocks | Use shared infrastructure and separate machine-specific definitions |

### BlockEntity Usage

| Classification | Meaning |
|---|---|
| Required | Needed for the block's behavior or data storage |
| Optional | May be used for future functionality |
| Not Required | Can be implemented using a normal Block |

## 3. Machine Implementation Tasks

MechanicalCrafter is assigned to the project lead and is excluded from this list.

All machines should use the shared multiblock infrastructure.

| ID | Machine | Main Purpose | BlockEntity | Implementation |
|---|---|---|---|---|
| MF-M001 | Crusher | Crush materials into powders and fragments | Required | [ ] |
| MF-M002 | Compressor | Compress and shape materials | Required | [ ] |
| MF-M003 | Extruder | Form materials into rods, tubes, and profiles | Required | [ ] |
| MF-M004 | Forge Hammer | Shape materials using pressure or impact | Required | [ ] |
| MF-M005 | Casting Machine | Cast molten materials into molds | Required | [ ] |
| MF-M006 | Arc Furnace | Process materials using an electric arc | Required | [ ] |
| MF-M007 | Induction Furnace | Heat materials using electromagnetic induction | Required | [ ] |
| MF-M008 | Alloy Smelter | Produce alloys from multiple materials | Required | [ ] |
| MF-M009 | Sintering Furnace | Bond and shape powdered materials | Required | [ ] |
| MF-M010 | Mixer | Mix materials and fluids | Required | [ ] |
| MF-M011 | Chemical Reactor | Produce substances through chemical reactions | Required | [ ] |
| MF-M012 | Distillation Tower | Separate liquid mixtures into components | Required | [ ] |
| MF-M013 | Centrifuge | Separate substances using rotation | Required | [ ] |
| MF-M014 | Electrolyzer | Decompose substances using electricity | Required | [ ] |
| MF-M015 | Crystallizer | Produce crystals from solutions | Required | [ ] |
| MF-M016 | Extractor | Extract specific components from materials | Required | [ ] |
| MF-M017 | Generator | Generate electrical energy | Required | [ ] |
| MF-M018 | Diesel Engine | Generate rotational power using fuel | Required | [ ] |
| MF-M019 | Electric Motor | Convert electrical energy into rotational power | Required | [ ] |
| MF-M020 | Nuclear Fission Reactor | Generate energy using nuclear fuel | Required | [ ] |
| MF-M021 | Fusion Reactor | Generate energy through fusion | Required | [ ] |
| MF-M022 | Energy Storage | Store and release energy | Required | [ ] |
| MF-M023 | Particle Accelerator | Perform advanced particle and material processing | Required | [ ] |
| MF-M024 | Precision Assembler | Assemble complex products from components | Required | [ ] |
| MF-M025 | Pipe | Transport fluids | Conditional | [ ] |
| MF-M026 | Pump | Move fluids | Required | [ ] |
| MF-M027 | Conveyor | Transport items | Conditional | [ ] |
| MF-M028 | Storage Tank | Store large amounts of fluids | Required | [ ] |

Machine IDs are provisional and must be checked against the existing registry before registration.

### Machine Developer Responsibilities

1. Register machine blocks.
2. Implement the Controller.
3. Select required input/output components.
4. Define multiblock structures in JSON.
5. Implement machine-specific processing logic.
6. Define recipes or operating conditions.
7. Implement required GUI and state displays.
8. Create or prepare textures and models.
9. Implement DataGen support.
10. Test machine behavior.

## 4. Common Blocks and Infrastructure

### 4.1 Machine Components

| Japanese Name | English Name | Main Purpose | BlockEntity | Implementation |
|---|---|---|---|---|
| 機械コントローラー | Machine Controller | Controls the entire machine | Required | [ ] |
| 機械ケーシング | Machine Casing | Forms the machine structure | Not Required | [ ] |
| 強化ケーシング | Reinforced Casing | Forms advanced machine structures | Not Required | [ ] |
| Input Bus | Input Bus | Supplies items to machines | Required | [ ] |
| Output Bus | Output Bus | Extracts items from machines | Required | [ ] |
| Energy Hatch | Energy Hatch | Transfers energy | Required | [ ] |
| Fluid Hatch | Fluid Hatch | Transfers fluids | Required | [ ] |
| Maintenance Hatch | Maintenance Hatch | Handles maintenance | Required | [ ] |
| Exhaust Hatch | Exhaust Hatch | Outputs exhaust | Required | [ ] |
| Muffler | Muffler | Processes exhaust and byproducts | Required | [ ] |
| Control Hatch | Control Hatch | Controls machine settings | Required | [ ] |
| Optical Hatch | Optical Hatch | Connects optical systems | Required | [ ] |

### 4.2 Energy Blocks

| Japanese Name | English Name | Main Purpose | BlockEntity | Implementation |
|---|---|---|---|---|
| 電気ケーブル | Electrical Cable | Transports electrical energy | Required | [ ] |
| 魔術エネルギー輸送管 | Magical Energy Conduit | Transports magical energy | Required | [ ] |
| エネルギー変換器 | Energy Converter | Converts energy types or voltage tiers | Required | [ ] |
| エネルギー分配器 | Energy Distributor | Distributes energy to multiple connections | Required | [ ] |
| エネルギー接続端子 | Energy Connector | Connects external energy equipment | Conditional | [ ] |

### 4.3 Fluid and Transportation Blocks

| Japanese Name | English Name | Main Purpose | BlockEntity | Implementation |
|---|---|---|---|---|
| 流体パイプ | Fluid Pipe | Transports fluids | Conditional | [ ] |
| 高圧流体パイプ | High-Pressure Fluid Pipe | Transports high-pressure fluids | Conditional | [ ] |
| ポンプ | Pump | Moves fluids | Required | [ ] |
| コンベア | Conveyor | Transports items | Conditional | [ ] |
| アイテム分配器 | Item Distributor | Distributes items | Required | [ ] |
| アイテム収集器 | Item Collector | Collects and transfers items | Required | [ ] |
| 貯蔵タンク | Storage Tank | Stores fluids | Required | [ ] |

### 4.4 Other Infrastructure

| Japanese Name | English Name | Main Purpose | BlockEntity | Implementation |
|---|---|---|---|---|
| 機械制御端末 | Machine Terminal | Displays and controls machines | Required | [ ] |
| 機械監視装置 | Machine Monitor | Monitors machine status | Required | [ ] |
| 工業用照明 | Industrial Light | Illuminates factories | Not Required | [ ] |
| 工業用装飾ブロック | Industrial Decorative Block | Factory decoration | Not Required | [ ] |

## 5. MF-IPM / Eternalization System

### 5.1 Definition

MF-IPM evolves existing multiblock machines into magical engineering machines.

This technology is called **Eternalization**.

Eternalization adds a dedicated structure around an existing machine and recognizes both structures as one integrated multiblock. The result is a large-scale, stable production factory.

It is not merely a speed upgrade. It changes the machine's production capacity, production standards, and available product types.

### 5.2 Effects

| Item | Effect |
|---|---|
| Production Amount | Greatly increased |
| Processing Time | Greatly reduced |
| Resource Consumption | Increased |
| Energy Consumption | Increased |
| Production Standard | Gains magical engineering production standards |
| Products | Can produce magic-infused products |
| Production Scale | Supports large-scale stable production |

### 5.3 Structure Rules

| Item | Specification |
|---|---|
| Target | Compatible multiblock machines |
| Placement | Around the original machine |
| Structure | Original machine and outer structure form one integrated multiblock |
| Equipment Count | One per machine |
| Effect Stacking | Not allowed |
| Structure Definition | JSON |
| Validation | Shared structure validation system |

### 5.4 Eternalization Blocks

| Japanese Name | English Name | Main Purpose | BlockEntity | Implementation |
|---|---|---|---|---|
| エターナルコントローラー | Eternal Controller | Controls the entire Eternalization structure | Required | [ ] |
| エターナルケーシング | Eternal Casing | Forms the outer structure | Not Required | [ ] |
| エターナル接続部 | Eternal Connector | Connects the original machine and outer structure | Required | [ ] |
| エターナル動力装置 | Eternal Power Unit | Supplies energy to the structure | Required | [ ] |
| エターナル制御装置 | Eternal Control Unit | Manages production capabilities and conditions | Required | [ ] |
| エターナル補助装置 | Eternal Auxiliary Unit | Provides additional production functions | Required | [ ] |
| エターナル安定化装置 | Eternal Stabilizer | Maintains stable large-scale production | Required | [ ] |

The exact number, placement, and performance of these blocks must be defined for each machine.

### 5.5 Magical Engineering Approaches

Magical engineering has two development approaches.

| Approach | Description |
|---|---|
| Scientific Approach | Develops industrial technology, production facilities, and energy control |
| Magical Approach | Develops magical phenomena, magical mechanisms, and applications of magic |

Eternalization is a foundational technology for the scientific approach.

The magical approach is developed separately. Both approaches must progress for the overall magical engineering technology system to advance.

## 6. Item Implementation Tasks

Items are organized into materials, processed products, fuels, machine components, and magical engineering materials.

| Japanese Name / Category | English Name / Category | Main Purpose | Implementation |
|---|---|---|---|
| 工業用素材 | Industrial Materials | Raw materials for machines and crafting | [ ] |
| 金属素材 | Metal Materials | Metal processing and machine construction | [ ] |
| 金属粉末 | Metal Dust | Powdered metal materials | [ ] |
| 金属板 | Metal Plates | Metal plates | [ ] |
| 金属棒 | Metal Rods | Metal rods | [ ] |
| 金属パイプ部品 | Metal Pipe Components | Machine and pipe construction | [ ] |
| 合金素材 | Alloy Materials | Materials produced by alloying | [ ] |
| 焼結素材 | Sintered Materials | Materials produced by sintering | [ ] |
| 化学加工品 | Chemical Products | Products of chemical processing | [ ] |
| 結晶素材 | Crystal Materials | Materials produced by crystallization | [ ] |
| 燃料 | Fuels | Fuel for generators and engines | [ ] |
| 機械部品 | Machine Parts | Machine construction | [ ] |
| 電子部品 | Electronic Components | Electrical and control equipment | [ ] |
| 精密部品 | Precision Components | Advanced machinery and research | [ ] |
| マイクロ燃料棒 | Micro Fuel Rod | Fuel-related component | [ ] |
| 魔法工学素材 | Magical Engineering Materials | Magical engineering equipment and products | [ ] |
| マジカニウム関連素材 | Magicanium Materials | Ma-related materials | [ ] |
| 魔術触媒 | Magical Catalyst | Magical processing and production | [ ] |
| 魔術内蔵部品 | Magic-Infused Components | Components with magical functions | [ ] |
| エターナル化部品 | Eternalization Components | Eternalization equipment | [ ] |
| エターナル化制御部品 | Eternalization Control Components | Eternalization control systems | [ ] |

Individual item IDs, material tiers, and recipes must be defined separately.

## 7. Entity Implementation Tasks

Specific entity types and behavior have not yet been finalized.

| Japanese Name | English Name | Main Purpose | Implementation |
|---|---|---|---|
| エンティティ共通基盤 | Entity Infrastructure | Entity registration and management | [ ] |
| 生物エンティティ | Living Entities | Animals and creatures | [ ] |
| 敵対エンティティ | Hostile Entities | Hostile creatures | [ ] |
| 中立エンティティ | Neutral Entities | Creatures with conditional hostility | [ ] |
| 友好エンティティ | Friendly Entities | Cooperative creatures | [ ] |
| 乗り物エンティティ | Vehicle Entities | Transportation | [ ] |
| 投射物エンティティ | Projectile Entities | Thrown or launched objects | [ ] |
| 特殊エンティティ | Special Entities | Entities with unique behavior | [ ] |

These are categories and implementation candidates, not finalized entity designs.

## 8. GUI and Display Tasks

| Japanese Name | English Name | Main Purpose | Implementation |
|---|---|---|---|
| 機械GUI | Machine GUI | Displays machine status and processing | [ ] |
| 機械レシピ表示 | Machine Recipe Display | Shows available recipes | [ ] |
| エネルギー表示 | Energy Display | Shows energy amount and supply | [ ] |
| 流体表示 | Fluid Display | Shows fluid type and capacity | [ ] |
| エターナル化状態表示 | Eternalization Status Display | Shows Eternalization status | [ ] |
| エターナル化管理GUI | Eternalization Management GUI | Displays production and equipment status | [ ] |

Use shared GUI components wherever possible.

## 9. DataGen and Resource Tasks

| Target | Generated or Created Content | Implementation |
|---|---|---|
| Block Models | BlockState and Block Models | [ ] |
| Item Models | Item Models | [ ] |
| Translations | Japanese and English | [ ] |
| Recipes | Recipe JSON | [ ] |
| Loot Tables | Loot Table JSON | [ ] |
| Tags | Block and Item Tags | [ ] |
| Sounds | Sound definitions | [ ] |
| Structure Definitions | Multiblock structure JSON | [ ] |
| Block Textures | Block textures | [ ] |
| Item Textures | Item textures | [ ] |
| Entity Models | Entity models | [ ] |
| Animations | Required animations | [ ] |
| GUI Assets | GUI backgrounds and icons | [ ] |
| Sounds | Machine sounds and effects | [ ] |

DataGen generates resources such as JSON files. It does not generate machine processing logic or BlockEntity implementations.

## 10. Required Deliverables

| Deliverable | Description |
|---|---|
| Source Code | Java or Kotlin implementation |
| Resources | Textures, models, JSON files, etc. |
| Translations | Japanese and English names |
| DataGen | Required data generation |
| Testing | In-game behavior verification |
| Implementation Notes | Explanation of implementation and behavior |
| Known Issues | Unimplemented features, bugs, and unresolved specifications |

### Completion Checklist

- [ ] Build succeeds.
- [ ] Content is registered correctly in Minecraft.
- [ ] Expected behavior works.
- [ ] Textures and models display correctly.
- [ ] Translations are registered.
- [ ] Required DataGen is implemented.
- [ ] Existing features are not adversely affected.
- [ ] The implementation can be explained.

## 11. Work Procedure

1. Choose an implementation target.
2. Review existing code and shared infrastructure.
3. Identify unresolved specifications.
4. Confirm required specifications with the project lead.
5. Implement the feature.
6. Build and test it.
7. Submit the completed work.

Do not independently decide unconfirmed specifications. Ask for clarification before implementing unclear requirements.

## 12. Current Responsibilities

| Role | Responsibilities |
|---|---|
| Project Lead | MechanicalCrafter design and implementation, shared infrastructure, specification decisions, integration |
| Members | Machine blocks, other blocks, items, entities, GUI, and resources |
| All Developers | Build verification, testing, and implementation updates |

MechanicalCrafter is assigned to the project lead. Other members should focus on the machines, blocks, items, entities, and related implementation tasks listed above.