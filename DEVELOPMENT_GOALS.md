# Modern and Fantasy - Development Goals

[日本語](#日本語) | [English](#english)

---

# 日本語

## 1. プロジェクト理念

### 1.1 基本理念

Modern and Fantasyは、現代的な工業技術とファンタジー世界の魔法体系を融合させた、統合型Minecraft MODの開発を目指す。

本プロジェクトは、単独で完結するブロックやアイテムを追加するだけのMODではなく、各機能が相互に関係し、より大きな技術体系とゲーム体験を形成することを重視する。

魔法、工業、エネルギー、機械、兵器、戦闘、探索などの要素を統合し、プレイヤーが自ら技術を発見・研究・構築・発展させられる環境を提供する。

### 1.2 目指すゲーム体験

Modern and Fantasyが目指す中心的なゲーム体験は、以下の要素を一つの循環として成立させることである。

1. 未知の地域やダンジョンを探索する。
2. 希少な資源、古代技術、未知の設計情報を発見する。
3. 発見した技術を研究・解析する。
4. 工業技術と魔法工学を利用して設備や兵器を開発する。
5. 建造した設備、兵器、個人の能力を組み合わせて戦力を構築する。
6. 強大な脅威に対して総力戦を行う。
7. 戦闘や探索で得た成果を利用し、さらなる技術発展を行う。

探索、技術開発、建設、戦闘は、それぞれ独立した遊びでありながら、互いに価値を生み出す構造とする。

### 1.3 ゲームデザインの方向性

本プロジェクトでは、以下の体験を重視する。

- **探索・発見：** 未知の地域、資源、古代技術、特殊な現象を発見する。
- **技術開発：** 発見した技術を研究し、新しい製造方法や機能を実現する。
- **建設・製造：** 機械、施設、兵器、エネルギー設備などを構築する。
- **戦闘・総力戦：** 個人の戦闘能力と構築した技術・設備・兵器を組み合わせて脅威に挑む。

最終的には、壮大な冒険と総力戦を一体化したゲーム体験を実現する。

### 1.4 開発分野

主要な開発分野は以下のとおり。

1. 魔法工学
2. 産業・製造技術
3. エネルギーシステム
4. 機械・兵器開発
5. 戦闘・アニメーション
6. 探索・ゲームプレイ
7. Core Foundation・共通ライブラリ
8. 描画・演出・ゲーム体験

これらを個別の機能として実装するだけでなく、相互に接続できる設計を目指す。

---

## 2. 開発原則

### 2.1 システム統合

各機能は独立した実装と責務を持ちながら、共通APIやインターフェースを通じて連携できることを基本とする。

### 2.2 再利用性

一度実装した基盤は、他の機械、兵器、設備、ゲームシステムでも再利用できるように設計する。

### 2.3 拡張性

新しいエネルギー、機械、モジュール、魔法、兵器などを追加する際、既存システムの大規模な変更を必要としない構造を目指す。

### 2.4 責務の分離

Core、API、Integration、内部処理、データ管理、GUI、描画、ゲームプレイ処理などの責務を明確に分離する。

### 2.5 互換性

既存のセーブデータ、機械データ、ネットワーク情報などを不用意に破壊しない。

データ形式や識別子を変更する場合は、必要に応じて移行処理を用意する。

### 2.6 品質

ビルド、テスト、コードレビュー、CIによる検証を開発工程に組み込む。

### 2.7 ゲーム体験の一貫性

個々の機能の性能や複雑さだけでなく、それがプレイヤーにどのような体験を提供するかを重視する。

追加するシステムは、探索・技術開発・建設・戦闘のいずれか、またはそれらの連携に意味を持つことを基本とする。

---

## 3. Core Foundation

### 3.1 基本構想

Core Foundationは、Modern and Fantasyを構成する各システムが共通して利用する中核基盤である。

MinecraftやForgeのバージョンが変化しても維持することを目標とする、設計上の契約と共通機能を管理する。

ここでいう不変性は、内部実装やコードを一切変更しないことではない。

システム間の責務、データの意味、基本的な接続契約を維持し、内部実装の変更や技術基盤の移植を可能にすることを意味する。

### 3.2 中核領域

Core Foundationは以下の領域で構成する。

#### 3.2.1 共通データ・識別基盤

- アイテム、ブロック、機械、兵器などの識別規則
- 共通データ定義
- 属性、素材、エネルギー種別の管理
- 設定値の管理
- データ登録・読み込みの共通規則

#### 3.2.2 エネルギー基盤

- エネルギー種別の定義
- 生成・輸送・消費の共通規格
- エネルギーネットワーク
- 接続点と供給・消費インターフェース
- エネルギー損失・変換の管理

#### 3.2.3 機械基盤

- 機械の共通インターフェース
- 機械の動作状態
- 入出力処理
- 接続ポート
- モジュール・拡張機構
- マルチブロック構造との連携

#### 3.2.4 戦闘基盤

- ダメージ計算
- 属性・耐性
- 状態異常
- 武器の共通仕様
- 攻撃・スキル処理
- 戦闘状態の管理

#### 3.2.5 保存・同期基盤

- ワールドデータの保存
- 機械・ネットワーク状態の保存
- プレイヤーデータの保存
- マルチプレイ時の同期
- データバージョン管理
- データ移行処理

#### 3.2.6 API・イベント基盤

- 各システム間の通信規則
- コンテンツ追加用API
- イベント通知
- 外部MODとの連携窓口
- 拡張機能の登録規則

### 3.3 システム階層

Modern and Fantasyは、以下の階層を基本とする。

| 階層 | 役割 |
|---|---|
| Core Foundation | 共通規格・基礎システム |
| Integration | Epic Fightや描画機能など外部システムとの連携 |
| Gameplay Systems | 魔法工学・機械・兵器・戦闘などのゲームシステム |
| Content | 個別の武器・機械・魔法・敵・ダンジョンなど |

Core Foundationは特定の外部MODに直接依存しない構造を目指す。

外部MODの仕様変更による影響は、原則としてIntegration層に集約する。

### 3.4 Core Foundationの完成条件

以下を満たした時点で、初期のCore Foundationをリリース可能な状態とする。

- 各中核領域の責務とインターフェースが定義されている。
- エネルギーの生成・輸送・消費が正常に動作する。
- 共通機械基盤を利用して新しい機械を追加できる。
- 戦闘基盤を利用して武器からダメージ処理まで成立する。
- ワールド・機械・ネットワークの保存と復元が正常に動作する。
- 新しいコンテンツを追加する際、Coreの大規模な変更を必要としない。
- 重大なクラッシュやデータ破損が発生しない。

Core Foundationの完成は、すべてのゲームコンテンツの完成を意味しない。

---

## 4. 開発言語・プログラミング環境

### 4.1 採用言語

本プロジェクトではJavaとKotlinを正式に採用する。

| 言語 | 位置付け |
|---|---|
| Java | 正式対応 |
| Kotlin | 正式対応 |

どちらか一方を優先言語として固定せず、開発者が利用しやすい言語を選択できるようにする。

### 4.2 パッケージ構造

共通のルートパッケージは以下とする。

`aaaminecraft.modern_fantasy`

JavaとKotlinでパッケージ体系を分割しない。

ソースディレクトリはGradleの標準構成に従い、JavaとKotlinを別々に配置する。

ただし、同じ機能に属するクラスは同じ論理パッケージに配置できるものとする。

### 4.3 API方針

JavaとKotlinの両方から利用しやすいAPIを提供する。

基本方針：

- 共通の処理・契約を一つのAPIとして定義する。
- Javaから利用しやすい公開インターフェースを維持する。
- Kotlin向けに拡張関数やプロパティなどを提供する。
- APIの動作・意味・戻り値の契約を統一する。
- 言語別に同一機能の実装を重複させない。

### 4.4 技術基盤

| 項目 | 採用 |
|---|---|
| Minecraft | 1.20.1 |
| Mod Loader | Forge |
| JVM | Java 17 |
| Build System | Gradle |
| Kotlin Runtime Support | KotlinForForge |
| Main Package | `aaaminecraft.modern_fantasy` |

---

## 5. 魔法工学システム

### 5.1 基本構想

魔法工学は、本プロジェクトの中心的なシステムの一つである。

魔法を単なる特殊効果として扱うのではなく、エネルギー、物質、機械、制御技術などと結びついた技術体系として扱う。

工業技術を基礎とし、その上にマジカニウムや魔術構造を利用した独自の技術体系を構築する。

魔法工学は一般的な工業技術を全面的に置き換えるものではなく、工業技術だけでは実現できない機能や、特定の状況で大きな価値を持つ技術として扱う。

### 5.2 マジカニウム（Ma）

マジカニウムは、本プロジェクトにおける魔法体系の中心となる架空元素である。

| 項目 | 定義 |
|---|---|
| 名称 | マジカニウム |
| 英名 | Magicanium |
| 元素記号 | Ma |
| 原子番号 | 123 |
| 分類 | 万有金属物質 |
| 特徴 | 固有のエネルギーを持つ元素 |

マジカニウムは魔法の法則を成立させる触媒として機能する。

#### 魔法核

マジカニウムは、通常の原子構造とは異なる魔法核を持つ。

魔法核の位置はK核の外側、L核の内側と定義する。

魔法核を持つ元素はマジカニウムのみである。

#### 魔術エネルギー

魔子がマジカニウムの魔法核を動かすことで仕事が発生し、魔術エネルギーとして扱われる。

魔子がマジカニウムに集まり、一定の容量を超えた際に魔術エネルギーが発生する。

#### 魔法属性

現在の属性体系：

- 火
- 風
- 地
- 水
- 氷
- 土壌
- 光
- 闇
- 植物
- 音

古代語とマジカニウムを触媒として魔術を成立させる体系を想定する。

魔法そのものは自然現象として世界に存在し、特定の場所や条件で発生する現象も存在する。

魔法工学による魔法の利用だけでなく、プレイヤー自身が魔法を発見・習得・行使する仕組みも扱う。

詳細な法則、属性間の相互作用、各魔法の実装仕様は個別に定義する。

### 5.3 魔法工学の用途

魔法工学は主に以下の用途を持つ。

- 魔術弾薬・魔術武器・魔術防具
- 特殊な戦闘設備
- 魔術エネルギーを利用した機械
- 高度な防衛設備
- 照明・暖房・食料支援など、一部の高消費な生活・環境設備

一般的な工業生産は工業技術を主体とし、魔法工学はそれを補完・拡張する。

---

## 6. エネルギーシステム

### 6.1 基本構想

エネルギーは、物理学における仕事をする能力を表す物理量として扱う。

本プロジェクトでは、電子エネルギーと魔術エネルギーを扱う。

### 6.2 エネルギー分類

- 電子エネルギー
- 魔術エネルギー

それぞれ異なる性質と定義を持つが、機械システムから利用できる共通の仕組みを目指す。

### 6.3 エネルギーネットワーク

エネルギーの生成、輸送、消費をネットワークとして管理する。

基本構成：

1. エネルギー生成
2. エネルギー輸送
3. エネルギー消費

設計方針：

- ネットワークを共有する。
- ケーブルや接続経路に応じた損失を扱う。
- 供給量を設定可能にする。
- 電圧階層を設ける。
- 電圧階層の変更時に変換処理を行う。
- 接続点を通じて機械とネットワークを接続する。
- グラフ構造とBFSによって接続関係を探索する。
- ネットワークをUUIDで識別する。
- ネットワークの統合・分割に対応できる構造を目指す。

初期段階では、独立したエネルギー貯蔵ブロックの導入を行わず、生成・輸送・消費の基盤を優先する。

---

## 7. 機械・製造システム

### 7.1 基本構想

機械は、エネルギーや素材を利用して処理を実行するシステムとして設計する。

機械ごとの固有処理と、共通の機械基盤を分離する。

### 7.2 Mechanical Crafter

Mechanical Crafterは、モジュールを交換することで機能を変更できる機械システムである。

モジュールによって入力スロット数、出力スロット数、処理内容などを変更する。

現在のモジュール定義：

| Module ID | Input Slots | Output Slots |
|---|---:|---:|
| `modern_fantasy:excavation` | 1 | 9 |
| `modern_fantasy:smelting` | 3 | 1 |
| `modern_fantasy:procession` | 4 | 2 |
| `modern_fantasy:metalworking` | 2 | 1 |

モジュール定義と機械本体の処理を分離し、将来的なモジュール追加を容易にする。

### 7.3 GUI

GUIは共通フレームワークを利用し、機械ごとに必要な表示や操作を追加する。

現在の設計方針：

- 共通Screen
- GUI定義
- GUIコンポーネント
- レイアウト
- 描画処理
- イベント処理
- アニメーション
- テクスチャ管理

機械固有のGUIと共通GUI基盤を分離する。

---

## 8. 兵器・研究開発システム

### 8.1 基本構想

兵器は、Modern and Fantasyにおける主要な技術開発・戦闘要素の一つである。

単なる攻撃用アイテムとしてではなく、研究、設計、製造、運用、改良を経て完成する技術体系として扱う。

兵器の価値は、攻撃性能だけでなく、開発過程、機械構造、動作演出、戦場への影響にも存在する。

### 8.2 兵器の規模

兵器は規模を限定せず、以下を扱う。

- 携行可能な個人用武器
- 大型火器
- 固定砲台
- 自動防衛設備
- 車両・大型機動兵器
- 大型魔術兵器
- 要塞に組み込まれた超大型兵器

個人用武器から巨大な施設兵器まで、一貫した兵器システムの中で扱うことを目指す。

### 8.3 研究・開発工程

兵器開発は、以下の工程を基本とする。

1. **技術発見：** 探索や戦闘を通じて設計図、技術資料、未知の素材などを入手する。
2. **解析・研究：** 発見した技術の構造、必要素材、動作原理などを解明する。
3. **設計：** 兵器の構成や必要設備、機能を決定する。
4. **試作：** 試作品を製造し、基本的な動作を実現する。
5. **実験・検証：** 性能や動作の安定性などを確認する。
6. **実用化：** 正式な兵器として製造・運用できる状態にする。
7. **改良：** 研究結果や実戦で得られた知見を利用して性能を発展させる。

研究は単純なポイント消費による解放だけではなく、設計・製造・実験を通じて技術を理解し、実現する過程を重視する。

### 8.4 兵器の設計思想

兵器は単純な上位互換だけでなく、それぞれ異なる設計思想を持つことを目指す。

例：

- 高出力型
- 連射型
- 魔術複合型
- 防衛型
- 広域制圧型
- 特殊効果型

具体的な性能、製造条件、運用条件は兵器ごとに定義する。

### 8.5 魔法工学との統合

工業技術を基礎として、魔法工学を組み合わせた兵器を開発できるようにする。

例：

- マジカニウム合金を利用した武器
- 属性や特殊効果を持つ弾薬
- 魔術エネルギーを利用する大型砲
- 魔術回路を組み込んだ防衛設備
- 工業機構と魔術機構を複合した大型兵器

魔法工学を利用しない工業兵器も独立した技術体系として成立させる。

### 8.6 運用方式

兵器は基本的に自動制御によって運用できる構造を目指す。

必要に応じてプレイヤーが直接操作できるようにする。

将来的にはNPCによる運用にも対応できる拡張性を考慮する。

自動制御、直接操作、NPC運用を兵器の性質に応じて使い分ける。

### 8.7 機械動作・演出

兵器は性能だけでなく、機械としての存在感と動作の説得力を重視する。

演出の対象：

- 大型機構の展開・収納
- 砲身や可動部の動作
- エネルギー充填
- 冷却・排熱
- 発射・攻撃動作
- 着弾・攻撃結果
- 大型機械の稼働演出

巨大な兵器ほど、その規模や構造に見合った動作・音響・視覚演出を持たせることを目指す。

### 8.8 戦場への影響

兵器や設備は、単にプレイヤーを補助するだけでなく、戦闘に直接参加し、戦況を変える存在とする。

個人の戦闘能力と、建造した設備・兵器・防衛網などを組み合わせて脅威に対抗する。

---

## 9. 戦闘・アニメーションシステム

### 9.1 基本構想

戦闘は独自のダメージ計算、武器仕様、属性、状態異常、スキルシステムを持つ構成を目指す。

Epic Fightを必須依存MODとして採用し、アニメーションおよび戦闘表現の基盤として活用する。

ただし、Modern and Fantasyのゲームルールや戦闘設計の所有権は本プロジェクトに置く。

Epic Fightとの連携は専用のIntegration Layerを通じて行い、Core FoundationがEpic Fightの内部実装に直接依存しない構造を目指す。

### 9.2 責務分担

| システム | 主な責務 |
|---|---|
| Modern and Fantasy Core | ダメージ、属性、武器性能、スキル、戦闘ルール |
| Combat Integration | Epic Fightとのデータ・処理連携 |
| Epic Fight | アニメーション再生、戦闘表現、対応するキャラクター制御 |
| MF Custom Animation | 独自武器・独自アクションのアニメーション |

Epic Fightのバージョン更新は互換性を検証したうえで管理し、無条件に追従しない。

### 9.3 アニメーション制作

- Blenderを使用したアニメーション制作
- Epic FightのBlenderBoneキットを標準骨格として使用
- 標準骨格を変更せずに利用
- アニメーション制作の基準は60 FPS

### 9.4 制作目標

近接戦闘アニメーションの最終目標は以下のとおり。

| 種類 | 目標数 |
|---|---:|
| 剣 | 15 |
| 槍 | 15 |
| 斧 | 15 |
| 刀 | 15 |
| 短剣 | 15 |
| 合計 | 75 |

初期段階では剣のアニメーション15種類を制作し、その後の共同開発へ展開する計画。

---

## 10. GUI・共通ライブラリ

GUIや機械システムなど、複数の機能から利用する基盤は共通ライブラリとして管理する。

現在のGUIフレームワーク構想：

- Core
- Component
- Layout
- Event
- Animation
- Texture

各機能は疎結合とし、個別の画面や機械が共通基盤に依存する構造を目指す。

---

## 11. 描画・演出システム

### 11.1 基本構想

Modern and Fantasyは、Minecraftのブロック構造やワールドを維持しながら、操作性、カメラ、描画、演出を高品質なアクションゲームに近づけることを目指す。

単に視覚効果を追加するのではなく、ゲーム体験の一部として演出を設計する。

### 11.2 開発方針

- キャラクター・武器・機械のアニメーション
- 高品質な視覚効果
- カメラ制御
- 大型兵器の動作演出
- ボスや重要イベントの演出
- 音響・環境音
- ライティング・シェーダー連携

### 11.3 外部技術との連携

描画・シェーダーなどの外部技術は、可能な限り独立したIntegration Layerで管理する。

外部MODに依存する機能と、Modern and Fantasy本体が提供する機能を区別し、互換性の維持を容易にする。

---

## 12. 開発・品質管理

### 12.1 基本方針

- Gitによるバージョン管理
- Gradleによるビルド管理
- GitHub Actionsによる自動ビルド
- コード品質の検証
- セキュリティ関連の検証
- ビルド成果物とレポートの保存
- 単体テスト・統合テスト
- 実際のゲーム環境での動作確認

### 12.2 互換性

Minecraft、Forge、Java、Kotlin、KotlinForForge、Epic Fightのバージョン整合性を維持する。

依存ライブラリの更新時には、開発環境だけでなく、生成したMODファイルの起動確認も行う。

Epic Fightなどの必須依存MODについては、対応バージョンを明示的に管理する。

### 12.3 データ管理

機械やネットワークなどの永続データは、識別子やデータ形式の安定性を重視する。

内部実装の変更が既存データを破壊しないように、必要に応じてデータ移行を用意する。

### 12.4 リリース条件

初回リリースでは、すべての予定コンテンツを完成させることを要求しない。

以下を満たすことを基本的なリリース条件とする。

- Core Foundationの中核機能が正常に動作する。
- 探索・技術発見・製造・戦闘の基本的な循環が成立する。
- 代表的な機械・武器・魔法・敵などを実際に利用できる。
- Epic Fightとの連携が正常に動作する。
- ワールドデータの保存・復元が正常に動作する。
- 重大なクラッシュやデータ破損が発生しない。
- 必須依存MODと対応バージョンが明示されている。

初回リリース後も、兵器、機械、魔法、探索地域、敵、演出などのコンテンツを継続的に追加する。

---

## 13. 開発段階

現在の開発内容と将来目標を混同しないため、以下の区分で管理する。

| 区分 | 意味 |
|---|---|
| Implemented | 実装済み |
| In Progress | 開発中 |
| Planned | 計画済み |
| Research | 調査・検証中 |
| Undecided | 未決定 |

個々の機能の完成状態は、実際のコードとテスト結果に基づいて更新する。

---

# English

## 1. Project Vision

### 1.1 Core Vision

Modern and Fantasy aims to develop an integrated Minecraft modification that combines modern industrial technology with the magical systems of a fantasy world.

The project focuses on more than adding individual blocks and items. Its goal is to create interconnected systems that form a larger technological framework and cohesive gameplay experience.

Magic, industry, energy, machinery, weapons, combat, and exploration are designed to work together.

### 1.2 Target Gameplay Experience

Modern and Fantasy aims to connect the following experiences into a unified gameplay loop:

1. Explore unknown regions and dungeons.
2. Discover rare resources, ancient technologies, and unknown blueprints.
3. Research and analyze discovered technologies.
4. Develop facilities and weapons using industrial technology and magic engineering.
5. Build military capabilities by combining personal abilities with constructed machinery and facilities.
6. Engage overwhelming threats through total warfare.
7. Use the results of exploration and combat to advance technological development further.

Exploration, technological development, construction, and combat should each provide meaningful gameplay while contributing to one another.

### 1.3 Gameplay Direction

The project emphasizes four major experiences:

- **Exploration and Discovery:** Discover unknown regions, resources, ancient technologies, and unusual phenomena.
- **Technological Development:** Research discovered technologies and develop new manufacturing methods and capabilities.
- **Construction and Manufacturing:** Build machinery, facilities, weapons, and energy infrastructure.
- **Combat and Total Warfare:** Combine personal combat abilities with constructed technologies, facilities, and weapons to confront powerful threats.

The ultimate goal is to deliver a grand adventure integrated with large-scale warfare.

### 1.4 Development Areas

The main development areas are:

1. Magic Engineering
2. Industry and Manufacturing
3. Energy Systems
4. Machinery and Weapon Development
5. Combat and Animation
6. Exploration and Gameplay
7. Core Foundation and Shared Libraries
8. Rendering, Presentation, and Gameplay Experience

These systems should be designed to interact with one another rather than remain isolated features.

---

## 2. Development Principles

### 2.1 System Integration

Each feature should have its own implementation and responsibilities while remaining capable of communicating through shared APIs and interfaces.

### 2.2 Reusability

Core implementations should be reusable across multiple machines, weapons, facilities, and gameplay systems.

### 2.3 Extensibility

New energy types, machines, modules, magical systems, and weapons should be addable without requiring large-scale changes to existing systems.

### 2.4 Separation of Responsibilities

Responsibilities among Core, APIs, integrations, internal logic, data management, GUI, rendering, and gameplay systems should be clearly separated.

### 2.5 Compatibility

Existing save data, machine data, and network information should not be broken unnecessarily.

When data formats or identifiers change, migration procedures should be provided when required.

### 2.6 Quality

Build verification, testing, code review, and CI should be integrated into the development process.

### 2.7 Gameplay Consistency

The project should prioritize the gameplay experience provided by each feature, not merely its technical complexity or performance.

New systems should contribute meaningfully to exploration, technological development, construction, combat, or the interaction between them.

---

## 3. Core Foundation

### 3.1 Core Concept

Core Foundation is the central infrastructure shared by the systems that make up Modern and Fantasy.

It manages the design contracts and common functionality intended to remain stable across future Minecraft and Forge version changes.

In this context, invariability does not mean that internal implementations or source code must never change.

It means preserving system responsibilities, data semantics, and fundamental integration contracts while allowing internal implementations and technical foundations to evolve.

### 3.2 Core Areas

Core Foundation consists of the following areas.

#### 3.2.1 Common Data and Identification

- Identification rules for items, blocks, machines, and weapons
- Common data definitions
- Management of attributes, materials, and energy types
- Configuration management
- Shared registration and loading rules

#### 3.2.2 Energy Infrastructure

- Energy type definitions
- Shared generation, transportation, and consumption contracts
- Energy networks
- Connection points and supply/consumption interfaces
- Energy loss and conversion management

#### 3.2.3 Machinery Infrastructure

- Common machine interfaces
- Machine operating states
- Input and output processing
- Connection ports
- Module and extension mechanisms
- Integration with multiblock structures

#### 3.2.4 Combat Infrastructure

- Damage calculation
- Attributes and resistances
- Status effects
- Common weapon specifications
- Attack and skill processing
- Combat state management

#### 3.2.5 Persistence and Synchronization

- World data persistence
- Machine and network state persistence
- Player data persistence
- Multiplayer synchronization
- Data version management
- Data migration

#### 3.2.6 API and Event Infrastructure

- Communication contracts between systems
- APIs for content extensions
- Event notifications
- Integration interfaces for external mods
- Extension registration rules

### 3.3 System Architecture

Modern and Fantasy follows the following architectural layers.

| Layer | Responsibility |
|---|---|
| Core Foundation | Shared contracts and fundamental systems |
| Integration | Integration with external systems such as Epic Fight and rendering technologies |
| Gameplay Systems | Magic engineering, machinery, weapons, and combat |
| Content | Individual weapons, machines, spells, enemies, and dungeons |

Core Foundation should not directly depend on specific external mods.

Changes in external mod specifications should generally be isolated within the Integration layer.

### 3.4 Core Foundation Completion Criteria

The initial Core Foundation is considered ready for release when:

- Responsibilities and interfaces for all core areas are defined.
- Energy generation, transportation, and consumption operate correctly.
- New machines can be implemented using the shared machinery infrastructure.
- Weapons can use the combat infrastructure from attack execution through damage processing.
- World, machine, and network data can be saved and restored correctly.
- New content can be added without large-scale Core modifications.
- No critical crashes or data corruption remain.

Completion of Core Foundation does not mean that all gameplay content is complete.

---

## 4. Languages and Development Environment

### 4.1 Supported Languages

This project officially supports both Java and Kotlin.

| Language | Status |
|---|---|
| Java | Officially supported |
| Kotlin | Officially supported |

Neither language is mandatory. Developers may choose the language they are most comfortable with.

### 4.2 Package Structure

The shared root package is:

`aaaminecraft.modern_fantasy`

Java and Kotlin must not have separate package hierarchies.

Source files are placed in their conventional Gradle source directories, but classes belonging to the same feature may share the same logical package.

### 4.3 API Policy

The project provides APIs that are accessible and convenient from both Java and Kotlin.

Core principles:

- Define shared functionality and contracts once.
- Maintain Java-friendly public interfaces.
- Provide Kotlin extensions and properties where appropriate.
- Keep API behavior and contracts consistent across languages.
- Avoid duplicating the implementation of the same functionality.

### 4.4 Technology Stack

| Item | Technology |
|---|---|
| Minecraft | 1.20.1 |
| Mod Loader | Forge |
| JVM | Java 17 |
| Build System | Gradle |
| Kotlin Runtime Support | KotlinForForge |
| Main Package | `aaaminecraft.modern_fantasy` |

---

## 5. Magic Engineering System

### 5.1 Core Concept

Magic Engineering is one of the central systems of this project.

Magic is not treated merely as a collection of special effects. It is part of a technological framework connected to energy, matter, machinery, and control systems.

Industrial technology serves as its foundation, upon which a distinct technological framework based on Magicanium and magical structures is developed.

Magic Engineering does not completely replace conventional industry. Instead, it provides capabilities that conventional industrial technology cannot achieve alone or offers significant advantages in specific situations.

### 5.2 Magicanium (Ma)

Magicanium is a fictional element at the center of the project's magical system.

| Property | Definition |
|---|---|
| Name | Magicanium |
| Symbol | Ma |
| Atomic Number | 123 |
| Classification | Universal Metallic Substance |
| Characteristic | An element with inherent energy |

Magicanium acts as a catalyst that enables magic to operate beyond ordinary physical laws.

#### Magic Nucleus

Magicanium possesses a unique magic nucleus.

Its position is defined as outside the K shell and inside the L shell.

Magicanium is the only element that possesses a magic nucleus.

#### Magical Energy

Magical energy is generated through work performed when magical particles move the magic nucleus of Magicanium.

Magical energy is produced when magical particles gather within Magicanium and exceed its capacity.

#### Magical Attributes

The currently defined attributes are:

- Fire
- Wind
- Earth
- Water
- Ice
- Soil
- Light
- Darkness
- Plant
- Sound

The magical system is intended to use an ancient language and Magicanium as a catalyst.

Magic itself exists as a natural phenomenon in the world, with certain phenomena occurring only in specific locations or under particular conditions.

In addition to magical applications through Magic Engineering, players should be able to discover, learn, and personally use magic.

Detailed laws, attribute interactions, and individual spell implementations will be specified separately.

### 5.3 Applications of Magic Engineering

Magic Engineering primarily supports the following applications:

- Magical ammunition, weapons, and armor
- Specialized combat facilities
- Machinery powered by magical energy
- Advanced defensive installations
- Limited high-consumption life and environmental systems, such as lighting, heating, and food support

Conventional industrial production remains primarily based on industrial technology, while Magic Engineering supplements and extends its capabilities.

---

## 6. Energy Systems

### 6.1 Core Concept

Energy is treated as a physical quantity representing the capacity to perform work.

The project handles electronic energy and magical energy.

### 6.2 Energy Types

- Electronic Energy
- Magical Energy

Each energy type has its own properties and definitions while remaining accessible through a shared machinery interface.

### 6.3 Energy Networks

Energy generation, transportation, and consumption are managed through networks.

Basic flow:

1. Energy Generation
2. Energy Transportation
3. Energy Consumption

Design principles:

- Shared network architecture
- Transmission losses based on cables and connection paths
- Configurable supply amounts
- Multiple voltage tiers
- Conversion when changing voltage tiers
- Machine connections through connection points
- Graph-based connectivity and BFS traversal
- UUID-based network identification
- Support for network merging and splitting

Independent energy storage blocks are excluded from the initial implementation priority. The first priority is the generation, transportation, and consumption infrastructure.

---

## 7. Machinery and Manufacturing

### 7.1 Core Concept

Machines are designed as systems that consume energy and materials to perform operations.

Machine-specific behavior should be separated from the shared machinery infrastructure.

### 7.2 Mechanical Crafter

Mechanical Crafter is a modular machine system whose functionality can be changed by replacing its installed module.

Modules define properties such as input slots, output slots, and processing behavior.

Current module definitions:

| Module ID | Input Slots | Output Slots |
|---|---:|---:|
| `modern_fantasy:excavation` | 1 | 9 |
| `modern_fantasy:smelting` | 3 | 1 |
| `modern_fantasy:procession` | 4 | 2 |
| `modern_fantasy:metalworking` | 2 | 1 |

Module definitions should remain separate from the machine's core implementation to simplify future extensions.

### 7.3 GUI

The GUI system uses a shared framework with machine-specific presentation and interaction components.

Current design areas:

- Common Screen
- GUI Definitions
- GUI Components
- Layout
- Rendering
- Event Handling
- Animation
- Texture Management

Machine-specific interfaces should remain separate from the shared GUI infrastructure.

---

## 8. Weapon and Research Development Systems

### 8.1 Core Concept

Weapons are one of the major technological development and combat elements of Modern and Fantasy.

They are not treated merely as offensive items. Instead, they are part of a technological framework developed through research, design, manufacturing, operation, and improvement.

The value of a weapon comes not only from its attack performance, but also from its development process, mechanical structure, operational presentation, and influence on the battlefield.

### 8.2 Weapon Scale

Weapon development is not limited to a particular scale.

The project aims to support:

- Portable personal weapons
- Heavy firearms
- Fixed artillery
- Automated defensive installations
- Vehicles and large mobile weapons
- Large-scale magical weapons
- Super-heavy weapons integrated into fortresses

Personal weapons and enormous facility-scale weapons should belong to a consistent weapon system.

### 8.3 Research and Development Process

Weapon development follows these stages:

1. **Technology Discovery:** Obtain blueprints, technical documents, and unknown materials through exploration and combat.
2. **Analysis and Research:** Investigate the structure, required materials, and operating principles of discovered technologies.
3. **Design:** Determine the weapon's configuration, required facilities, and functionality.
4. **Prototyping:** Manufacture a prototype and establish its basic functionality.
5. **Testing and Verification:** Evaluate performance and operational stability.
6. **Deployment:** Make the weapon available for regular production and operation.
7. **Improvement:** Use research results and knowledge gained through actual combat to improve performance.

Research should not rely solely on spending points to unlock weapons. It should emphasize the process of understanding and realizing technologies through design, manufacturing, and experimentation.

### 8.4 Weapon Design Philosophy

Weapons should have distinct design philosophies rather than existing only as simple upgrades.

Examples include:

- High-output weapons
- Rapid-fire weapons
- Magic-integrated weapons
- Defensive weapons
- Area-control weapons
- Special-effect weapons

Specific performance, manufacturing requirements, and operating conditions will be defined individually for each weapon.

### 8.5 Integration with Magic Engineering

Industrial technology serves as the foundation for weapons that combine conventional machinery with Magic Engineering.

Examples include:

- Weapons using Magicanium alloys
- Ammunition with elemental or special effects
- Heavy artillery powered by magical energy
- Defensive installations incorporating magical circuits
- Large weapons combining industrial and magical mechanisms

Industrial weapons that do not use Magic Engineering must also remain viable as an independent technological approach.

### 8.6 Operation Methods

Weapons should primarily support automated operation.

Players should also be able to directly operate weapons when appropriate.

Future extensibility for NPC-operated weapons should be considered.

Automated control, direct operation, and NPC operation should be selected according to the characteristics of each weapon.

### 8.7 Mechanical Operation and Presentation

Weapons should emphasize not only performance, but also their presence and credibility as functioning machines.

Presentation elements include:

- Deployment and retraction of large mechanisms
- Movement of barrels and mechanical components
- Energy charging
- Cooling and heat dissipation
- Firing and attack animations
- Impact and attack results
- Operation of large machinery

The larger the weapon, the more its animations, audio, and visual effects should reflect its scale and mechanical structure.

### 8.8 Battlefield Impact

Weapons and facilities should not merely support the player. They should directly participate in combat and influence the battlefield.

Players should combine personal combat abilities with constructed facilities, weapons, and defensive networks to confront powerful threats.

---

## 9. Combat and Animation Systems

### 9.1 Core Concept

The combat system aims to provide custom damage calculation, weapon specifications, attributes, status effects, and skill systems.

Epic Fight is adopted as a required dependency and used as a foundation for animation and combat presentation.

However, Modern and Fantasy retains ownership of its gameplay rules and combat design.

Integration with Epic Fight should be handled through a dedicated Integration Layer. Core Foundation should not directly depend on Epic Fight's internal implementation.

### 9.2 Responsibility Separation

| System | Main Responsibilities |
|---|---|
| Modern and Fantasy Core | Damage, attributes, weapon performance, skills, and combat rules |
| Combat Integration | Data and process integration with Epic Fight |
| Epic Fight | Animation playback, combat presentation, and supported character control |
| MF Custom Animation | Custom weapon and action animations |

Epic Fight updates must be managed through explicit compatibility verification rather than automatic adoption of every new version.

### 9.3 Animation Production

- Animation production using Blender
- Epic Fight BlenderBone Kit as the standard skeleton
- Standard skeleton used without modification
- Animation production target: 60 FPS

### 9.4 Production Goals

The long-term target for melee combat animations is:

| Category | Target |
|---|---:|
| Sword | 15 |
| Spear | 15 |
| Axe | 15 |
| Katana | 15 |
| Dagger | 15 |
| Total | 75 |

The initial production phase focuses on 15 sword animations, followed by collaborative development.

---

## 10. GUI and Shared Libraries

Infrastructure used by multiple systems should be maintained as shared libraries.

Current GUI framework areas:

- Core
- Component
- Layout
- Event
- Animation
- Texture

These components should remain loosely coupled so that individual machines and screens can reuse the shared infrastructure.

---

## 11. Rendering and Presentation Systems

### 11.1 Core Concept

Modern and Fantasy aims to retain Minecraft's block-based world structure while bringing controls, camera behavior, rendering, and presentation closer to high-quality action games.

The goal is not simply to add visual effects, but to design presentation as an integral part of the gameplay experience.

### 11.2 Development Areas

- Character, weapon, and machinery animations
- High-quality visual effects
- Camera control
- Large weapon operation sequences
- Boss and important event presentation
- Audio and environmental sound
- Lighting and shader integration

### 11.3 External Technology Integration

External rendering and shader technologies should be managed through independent Integration layers whenever possible.

Features provided by external mods must be distinguished from features implemented directly by Modern and Fantasy to simplify compatibility management.

---

## 12. Development and Quality Management

### 12.1 General Policy

- Version control using Git
- Build management using Gradle
- Automated builds using GitHub Actions
- Code quality verification
- Security-related verification
- Preservation of build artifacts and reports
- Unit and integration testing
- Verification in an actual game environment

### 12.2 Compatibility

Maintain compatibility across Minecraft, Forge, Java, Kotlin, KotlinForForge, and Epic Fight versions.

Dependency updates must be tested not only in the development environment but also with the packaged modification.

Required dependencies such as Epic Fight must have explicitly managed supported versions.

### 12.3 Data Management

Persistent data for machines and networks should prioritize stable identifiers and data formats.

When internal implementations change, migration procedures should be considered to prevent existing data from becoming unusable.

### 12.4 Release Criteria

The initial release does not require every planned content feature to be completed.

The following conditions define the basic release requirements:

- Core Foundation's essential functionality operates correctly.
- The basic gameplay loop of exploration, technology discovery, manufacturing, and combat is established.
- Representative machines, weapons, magical systems, and enemies are usable.
- Epic Fight integration operates correctly.
- World data can be saved and restored correctly.
- No critical crashes or data corruption remain.
- Required dependencies and supported versions are clearly documented.

After the initial release, weapons, machinery, magic, exploration regions, enemies, and presentation features will continue to be developed and added.

---

## 13. Development Status

To distinguish implemented functionality from future objectives, development status is managed using the following categories.

| Status | Meaning |
|---|---|
| Implemented | Implemented |
| In Progress | Currently being developed |
| Planned | Planned |
| Research | Under investigation or testing |
| Undecided | Not yet decided |

The status of each feature must be updated based on actual source code and test results.