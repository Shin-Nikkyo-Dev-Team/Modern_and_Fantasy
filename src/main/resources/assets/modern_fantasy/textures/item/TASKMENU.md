# Modern and Fantasy - Team Development Tasks

## 1. プロジェクト概要

Modern and Fantasyは、Minecraft Forge 1.20.1向けの魔法工学・産業・戦闘・探索を扱う大型MODです。

### 開発環境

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

JavaとKotlinはどちらを使用しても構いません。得意な言語を選択してください。

ただし、同じ機能を持つクラスをJava用・Kotlin用に二重実装することは禁止します。パッケージ体系も言語によって分割しません。

---

## 2. 開発共通ルール

### 2.1 基本方針

| 項目 | ルール |
|---|---|
| 実装対象 | Modern and Fantasy本体に追加する機能 |
| 設計 | 既存の共通システムを優先して利用する |
| 再利用性 | 同じ処理を複数のクラスに重複実装しない |
| 拡張性 | 将来的な機能追加を想定した設計にする |
| 命名 | `modern_fantasy` のMod IDに準拠 |
| パッケージ | `aaaminecraft.modern_fantasy` 以下に配置 |
| データ | 可能な限りDataGenを利用 |
| レシピ | 共通RecipeType方式を利用 |
| マルチブロック | 共通基盤を利用し、機械固有の構造定義を分離する |

### 2.2 マルチブロック機械の共通構成

Modern and Fantasyの機械は、原則としてマルチブロック方式で実装します。

共通構成として、次のブロックを扱います。

| ブロック | 役割 |
|---|---|
| Controller | 機械全体の制御・処理 |
| Input Bus | アイテム入力 |
| Output Bus | アイテム出力 |
| Energy Hatch | エネルギーの入出力 |
| Fluid Hatch | 液体の入出力 |
| Casing | 機械構造の外装・構成部品 |
| Maintenance Hatch | メンテナンス機能 |
| Exhaust Hatch | 排気機能 |
| Muffler | 排気・排出物の処理 |
| Control Hatch | 制御機能 |
| Optical Hatch | 光学系の接続・制御 |

Maintenance Hatch以降は、機械ごとに必要性を判断します。すべての機械に全種類を設置するわけではありません。

### 2.3 マルチブロックの実装方式

| 項目 | 採用方式 |
|---|---|
| 構造定義 | JSON方式 |
| レシピ | 共通RecipeType方式 |
| 機械処理 | 機械固有の処理を実装 |
| 入出力 | 共通の入出力基盤を利用 |
| 構造判定 | 共通基盤を利用 |

機械を追加するときは、共通基盤を利用し、構造定義・処理内容・必要な入出力だけを機械ごとに実装する方針です。

---

## 3. 機械ブロックの実装担当

以下は、現在の機械候補からMechanicalCrafterを除いた実装対象です。

すべての機械について、共通のマルチブロック基盤を利用することを前提とします。

| ID | 機械名 | 主な役割 | 実装内容 | 仕様状態 |
|---|---|---|---|---|
| MF-M001 | 発電機 | エネルギー生成 | 燃料・入力資源などからエネルギーを生成する機械 | 詳細要相談 |
| MF-M002 | ディーゼルエンジン | 動力・エネルギー生成 | 燃料を利用するエンジン系機械 | 詳細要相談 |
| MF-M003 | モーター | 動力変換 | 電気エネルギーを動力へ変換する機械 | 詳細要相談 |
| MF-M004 | パイプ | 流体輸送 | 液体などを輸送する設備 | 接続・輸送仕様要相談 |
| MF-M005 | 化学反応室 | 化学処理 | 化学反応による素材・物質の生成 | 詳細要相談 |
| MF-M006 | 粒子加速器 | 高度な物質・粒子処理 | 粒子を利用した高度な加工・処理 | 詳細要相談 |
| MF-M007 | マイクロ燃料棒 | 燃料関連 | 燃料として利用する部品・アイテム | ブロックかアイテムか要相談 |
| MF-M008 | メカニカルミキサー | 混合処理 | 複数の素材を混合する機械 | 詳細要相談 |
| MF-M009 | 粉砕加工機 | 粉砕処理 | 素材を粉砕して別の素材へ加工する機械 | 詳細要相談 |
| MF-M010 | メカニカルプレス | 圧縮・成形 | 素材を圧縮・成形する機械 | 詳細要相談 |
| MF-M011 | アーク加工機 | 電気的加工 | アークを利用した加工機械 | 詳細要相談 |

※IDは管理用の仮割り当てです。既存の正式な機械IDと照合してから登録してください。

### 機械担当者の作業範囲

担当する機械について、次の作業を行います。

1. 機械のブロック登録
2. Controllerの実装
3. 必要な入出力ブロックの選定
4. マルチブロック構造のJSON定義
5. 機械固有の処理ロジック
6. レシピ定義
7. 必要なGUI・状態表示
8. テクスチャ・モデルの作成または準備
9. 動作確認

### 機械実装で守ること

- 機械固有の処理を共通基盤に直接埋め込まない。
- 入出力処理を独自に再実装しない。
- 構造定義をJava/Kotlinコードに直接大量記述せず、JSON方式を利用する。
- 機械の処理時間、消費エネルギー、生産量などは、未確定のものを独断で決めない。
- 既存のMODや現実の機械を参考にしてよいが、Modern and Fantasyの仕様に合わせる。

---

## 4. 通常ブロック・設備の実装担当

機械以外にも、世界の産業・魔法工学を構成するブロックを実装します。

| 対象 | 主な役割 | 実装内容 | 仕様状態 |
|---|---|---|---|
| 電気ケーブル | 電気エネルギー輸送 | 接続・ネットワーク参加・エネルギー輸送 | エネルギーネットワーク基盤に準拠 |
| 魔術エネルギー輸送設備 | 魔術エネルギー輸送 | 魔術エネルギーの接続・輸送 | 詳細要相談 |
| 機械ケーシング | 機械構造 | マルチブロックの外装・構成ブロック | 共通構成に準拠 |
| Input Bus | アイテム入力 | 機械へのアイテム供給 | 共通構成に準拠 |
| Output Bus | アイテム出力 | 機械からのアイテム排出 | 共通構成に準拠 |
| Energy Hatch | エネルギー接続 | エネルギーネットワークとの接続 | 共通構成に準拠 |
| Fluid Hatch | 液体接続 | 液体の入出力 | 共通構成に準拠 |
| Maintenance Hatch | メンテナンス | 機械の保守機能 | 詳細要相談 |
| Exhaust Hatch | 排気 | 排気の排出 | 詳細要相談 |
| Muffler | 排気処理 | 排気・排出物の処理 | 詳細要相談 |
| Control Hatch | 制御接続 | 機械の制御・設定 | 詳細要相談 |
| Optical Hatch | 光学接続 | 光学系の接続・制御 | 詳細要相談 |

### MF-IPM（魔法工学強化設備）

MF-IPMは、既存の機械を魔法工学的に進化させる設備です。

| 項目 | 仕様 |
|---|---|
| 基本概念 | 既存機械と外周設備を一体として認識させる |
| 対象 | 対応する機械 |
| 接続形態 | 機械の外周に設備を配置 |
| 接続数 | 対象機械ごとに定義 |
| 重複 | 1機械につき1設備。効果の重複なし |
| 効果 | 生産量増加・処理時間短縮など |
| 代償 | 資源消費量・エネルギー消費量の増加 |
| 特別な効果 | 魔法工学生産規格・魔術内蔵製品の獲得 |

MF-IPMは単純な速度強化設備ではありません。機械そのものを魔法工学機械へ進化させるシステムです。

実装担当は、共通のIPM基盤を利用し、対象機械ごとの対応定義や外周構造の定義を担当します。

---

## 5. アイテムの実装担当

アイテムは、素材・加工品・燃料・機械部品などに分類して管理します。

| 分類 | 実装対象 | 用途 | 仕様状態 |
|---|---|---|---|
| 素材 | 工業用素材 | 機械加工・クラフトの原料 | 個別素材要相談 |
| 金属素材 | 金属系アイテム | 部品・機械・設備の製作 | 個別素材要相談 |
| 加工品 | 粉末・板材・部品など | 機械加工後の製品 | 個別アイテム要相談 |
| 燃料 | 燃料系アイテム | 発電機・エンジンなどへの供給 | 対応機械と要調整 |
| 機械部品 | 機械構成部品 | 機械・設備のクラフト | 個別部品要相談 |
| 魔法工学素材 | 魔法工学用素材 | 魔法工学機械・製品の製作 | 詳細要相談 |
| マジカニウム関連 | Ma関連素材 | 魔法工学・魔術関連の素材 | アイテム構成要相談 |

### アイテム担当者の作業範囲

1. アイテムの登録
2. アイテム名・翻訳の登録
3. テクスチャの作成
4. 必要なクリエイティブタブへの登録
5. 必要に応じたレシピの追加
6. 使用する機械・ブロックとの連携確認

### 注意事項

マジカニウム（Ma）は世界観上の設定が存在しますが、具体的なアイテムID・アイテム形態・加工段階などは別途決定が必要です。

未決定の素材を独断で追加するのではなく、まず担当者が素材案を作成し、プロジェクト側で確認してから実装してください。

---

## 6. エンティティの実装担当

現時点では、実装対象となるエンティティの種類・能力・行動仕様は確定していません。

そのため、エンティティ担当者には、まず実装基盤の調査・試作と、追加候補の提案を担当してもらいます。

| 対象 | 想定する役割 | 作業内容 | 仕様状態 |
|---|---|---|---|
| エンティティ共通基盤 | Entity登録・管理 | EntityType登録、属性、基本設定 | 実装方式要相談 |
| Mob | 生物・敵対存在 | Entityの基本実装、属性、AI | 対象未確定 |
| 動物系Entity | 生物 | 移動・行動・必要なAI | 対象未確定 |
| 敵対系Entity | 戦闘 | 攻撃・移動・ターゲット判定 | 対象未確定 |
| その他Entity | 特殊な存在 | 用途に応じた独自処理 | 対象未確定 |

### エンティティ担当者の作業範囲

1. EntityTypeの登録方法を調査
2. Entityの基本クラスを実装
3. 属性・AI・移動処理の試作
4. モデル・テクスチャの作成または準備
5. スポーン方法の実装
6. 動作確認

ただし、具体的なMobや動物などの種類は、プロジェクト側で承認されるまでは確定事項として扱いません。

---

## 7. 担当者が提出する成果物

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

### 実装完了の条件

次の条件を満たしたら、担当機能の実装完了とします。

- [ ] ビルドが成功する
- [ ] Minecraft内で正常に登録される
- [ ] 想定した動作をする
- [ ] テクスチャ・モデルが正常に表示される
- [ ] 翻訳が登録されている
- [ ] 既存機能に悪影響を与えない
- [ ] 実装内容を説明できる

---

## 8. 作業開始の手順

作業は次の順番で進めてください。

1. 担当したい実装対象を決める。
2. 既存コード・共通基盤を確認する。
3. 仕様が確定していない部分を整理する。
4. 必要な仕様をプロジェクト責任者に確認する。
5. 実装する。
6. ビルド・動作確認を行う。
7. 完成したものを提出する。

**仕様が決まっていない部分を独断で実装しないでください。**

不明点があれば、実装を進める前に確認してください。

---

## 9. 現時点の担当範囲

| 担当 | 作業 |
|---|---|
| プロジェクト責任者 | MechanicalCrafterの設計・実装、共通基盤の管理、仕様決定、統合 |
| メンバー | 機械ブロック、通常ブロック、アイテム、エンティティなどの実装 |
| 全開発者 | ビルド確認、動作確認、実装内容の共有 |

MechanicalCrafterはプロジェクト責任者が担当します。ほかのメンバーは、上記の機械・ブロック・アイテム・エンティティを中心に担当してください。

---

## English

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

Developers may choose either Java or Kotlin.

However, do not implement the same functionality twice in separate Java and Kotlin classes. Both languages share the same package structure.

## 2. Common Development Rules

| Item | Rule |
|---|---|
| Implementation Target | Features for the Modern and Fantasy mod |
| Architecture | Prefer existing shared systems |
| Reusability | Avoid duplicate implementations |
| Extensibility | Design for future expansion |
| Naming | Follow the `modern_fantasy` Mod ID |
| Packages | Place classes under `aaaminecraft.modern_fantasy` |
| Data | Use DataGen whenever practical |
| Recipes | Use the shared RecipeType approach |
| Multiblocks | Use shared infrastructure and separate machine-specific definitions |

### Common Multiblock Components

| Block | Responsibility |
|---|---|
| Controller | Machine control and processing |
| Input Bus | Item input |
| Output Bus | Item output |
| Energy Hatch | Energy input/output |
| Fluid Hatch | Fluid input/output |
| Casing | Machine structure and exterior |
| Maintenance Hatch | Maintenance |
| Exhaust Hatch | Exhaust handling |
| Muffler | Exhaust processing |
| Control Hatch | Machine control |
| Optical Hatch | Optical connection and control |

Optional components are selected according to each machine's requirements. Not every machine needs every component.

### Multiblock Implementation

| Item | Approach |
|---|---|
| Structure Definition | JSON |
| Recipes | Shared RecipeType |
| Machine Processing | Machine-specific logic |
| Input/Output | Shared infrastructure |
| Structure Validation | Shared infrastructure |

Machine-specific code should focus on structure definitions and processing logic rather than reimplementing shared systems.

## 3. Machine Implementation Tasks

The following machine candidates are available for assignment, excluding MechanicalCrafter, which is handled by the project lead.

| ID | Machine | Main Purpose | Implementation Scope | Status |
|---|---|---|---|---|
| MF-M001 | Generator | Energy generation | Generate energy from fuel or input resources | Details TBD |
| MF-M002 | Diesel Engine | Power and energy generation | Engine using fuel | Details TBD |
| MF-M003 | Motor | Power conversion | Convert electrical energy into mechanical power | Details TBD |
| MF-M004 | Pipe | Fluid transportation | Connections and fluid transportation | Details TBD |
| MF-M005 | Chemical Reactor | Chemical processing | Produce materials through chemical reactions | Details TBD |
| MF-M006 | Particle Accelerator | Advanced material/particle processing | Advanced processing using particles | Details TBD |
| MF-M007 | Micro Fuel Rod | Fuel-related component | Fuel component or item | Block/item form TBD |
| MF-M008 | Mechanical Mixer | Mixing | Mix multiple materials | Details TBD |
| MF-M009 | Crusher | Crushing | Process materials into crushed products | Details TBD |
| MF-M010 | Mechanical Press | Compression and forming | Compress and shape materials | Details TBD |
| MF-M011 | Arc Processing Machine | Electrical processing | Process materials using an electric arc | Details TBD |

Machine IDs are provisional management identifiers and must be checked against the existing official ID registry before registration.

### Machine Developer Responsibilities

1. Register machine blocks.
2. Implement the Controller.
3. Select required input/output components.
4. Define the multiblock structure in JSON.
5. Implement machine-specific processing logic.
6. Define recipes.
7. Implement required GUI and state displays.
8. Create or prepare textures and models.
9. Test machine behavior.

Do not independently determine unconfirmed processing times, energy consumption, or production amounts.

## 4. Other Blocks and Infrastructure

| Target | Purpose | Implementation Scope | Status |
|---|---|---|---|
| Electrical Cable | Electrical energy transport | Connections and network participation | Follow energy network infrastructure |
| Magical Energy Transport | Magical energy transport | Connections and transportation | Details TBD |
| Machine Casing | Machine structure | Multiblock exterior and structural components | Follow common structure |
| Input Bus | Item input | Supply items to machines | Common component |
| Output Bus | Item output | Extract items from machines | Common component |
| Energy Hatch | Energy connection | Connect to energy networks | Common component |
| Fluid Hatch | Fluid connection | Fluid input/output | Common component |
| Maintenance Hatch | Maintenance | Machine maintenance | Details TBD |
| Exhaust Hatch | Exhaust | Exhaust output | Details TBD |
| Muffler | Exhaust processing | Handle exhaust and byproducts | Details TBD |
| Control Hatch | Control connection | Machine control and configuration | Details TBD |
| Optical Hatch | Optical connection | Optical connection and control | Details TBD |

### MF-IPM (Magical Engineering Enhancement Equipment)

MF-IPM evolves an existing machine into a magical engineering machine by integrating the machine with surrounding equipment.

| Item | Specification |
|---|---|
| Concept | Recognize the machine and surrounding equipment as one structure |
| Target | Compatible machines |
| Placement | Equipment placed around the target machine |
| Connection Count | Defined per machine |
| Stacking | One equipment unit per machine; effects do not stack |
| Effects | Increased production and reduced processing time |
| Trade-off | Increased resource and energy consumption |
| Special Benefits | Access to magical engineering production standards and magic-infused products |

MF-IPM is not merely a speed upgrade. It evolves the machine itself into a magical engineering machine.

Developers should use the shared IPM infrastructure and implement machine-specific compatibility and structure definitions.

## 5. Item Implementation Tasks

Items are organized into materials, processed products, fuels, and machine components.

| Category | Target | Purpose | Status |
|---|---|---|---|
| Materials | Industrial materials | Raw materials for processing and crafting | Individual items TBD |
| Metals | Metal materials | Components and machine construction | Individual items TBD |
| Processed Products | Powders, plates, components, etc. | Products of machine processing | Individual items TBD |
| Fuels | Fuel items | Supply to generators and engines | Coordinate with machines |
| Machine Parts | Mechanical components | Machine and equipment crafting | Individual items TBD |
| Magical Engineering Materials | Magical engineering materials | Construction of magical engineering machines and products | Details TBD |
| Magicanium Materials | Ma-related materials | Magical engineering and magic-related materials | Item forms TBD |

### Item Developer Responsibilities

1. Register items.
2. Add item names and translations.
3. Create textures.
4. Register items in appropriate creative tabs.
5. Add recipes when necessary.
6. Verify compatibility with machines and blocks.

The lore of Magicanium (Ma) exists, but its exact item IDs, forms, and processing stages have not yet been finalized. Propose items for review before implementing unconfirmed designs.

## 6. Entity Implementation Tasks

Specific entity types, abilities, and behavior specifications have not yet been finalized.

Entity developers should initially focus on researching and prototyping the implementation infrastructure and proposing potential entity types.

| Target | Intended Role | Work Scope | Status |
|---|---|---|---|
| Common Entity Infrastructure | Entity registration and management | EntityType registration, attributes, basic settings | Implementation approach TBD |
| Mob | Creatures and hostile entities | Basic entity implementation, attributes, AI | Target TBD |
| Animal Entities | Living creatures | Movement, behavior, required AI | Target TBD |
| Hostile Entities | Combat | Attacks, movement, target detection | Target TBD |
| Other Entities | Special entities | Custom behavior for specific purposes | Target TBD |

### Entity Developer Responsibilities

1. Research EntityType registration.
2. Implement a basic entity class.
3. Prototype attributes, AI, and movement.
4. Create or prepare models and textures.
5. Implement spawning methods.
6. Test entity behavior.

Do not treat unapproved entity concepts as finalized specifications.

## 7. Required Deliverables

| Deliverable | Description |
|---|---|
| Source Code | Java or Kotlin implementation |
| Resources | Textures, models, JSON files, etc. |
| Translations | Japanese and English names |
| DataGen | Required data generation |
| Testing | In-game behavior verification |
| Implementation Notes | Explanation of what was implemented and how it works |
| Known Issues | Unimplemented features, bugs, and unresolved specifications |

### Completion Checklist

- [ ] Build succeeds.
- [ ] Content is registered correctly in Minecraft.
- [ ] Expected behavior works.
- [ ] Textures and models display correctly.
- [ ] Translations are registered.
- [ ] Existing features are not adversely affected.
- [ ] The implementation can be explained.

## 8. Work Procedure

1. Choose an implementation target.
2. Review existing code and shared infrastructure.
3. Identify unresolved specifications.
4. Confirm required specifications with the project lead.
5. Implement the feature.
6. Build and test it.
7. Submit the completed work.

**Do not independently decide unconfirmed specifications.**

Ask for clarification before implementing unclear requirements.

## 9. Current Responsibilities

| Role | Responsibilities |
|---|---|
| Project Lead | MechanicalCrafter design and implementation, shared infrastructure, specification decisions, integration |
| Members | Machine blocks, other blocks, items, entities, and related implementation |
| All Developers | Build verification, testing, and implementation updates |

MechanicalCrafter is assigned to the project lead. Other members should focus on the machines, blocks, items, and entities listed above.