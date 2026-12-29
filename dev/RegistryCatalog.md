# Modern and Fantasy-Game Object Registry Catalog

> 対象：Minecraft Forge 1.20./ Modern and Fantasy
> 目的：登録するItemやBlockなどのゲームオブジェクトの登録状況を一目でわかるようにする。

---

## カタログについて
このカタログは、Modern and Fantasyに出てくる全てのゲームオブジェクトの登録状況を一覧で閲覧できるようにしたもの。
ゲームオブジェクト別に表が違う。

---

## 2. ステータス規則

| 表記 | 意味 |
|---|---|
| `TODO` | 未登録・未着手 |
| `IN_PROGRESS` | 登録作業中 |
| `COMPLETED` | ゲームオブジェクト登録完了 |
| `REVIEW` | 分類・実装先・仕様の確認が必要(実装列でのみ使用可能) |

### System

| システム名 | パッケージ | 具体的な仕様・提供機能 | 制作して安定動作したか |
|---|---|---|---|
| マルチブロックシステム | logics.multiblock | JSON等で定義された構造データの読み込み、構造照合、向き・配置判定、マルチブロックの形成・解除、定義の再読み込みを提供する。各機械の個別処理は担当しない。 | - |
| FE電力エネルギーシステム| logics.energy|　FEを使用したエネルギーの受け渡しシステム。| -|
| 魔力エネルギーシステム | logics.magicenergy | Magicanium由来の魔力エネルギーを扱う共通仕様を提供する。魔力の保持量、容量、受け入れ・抽出、変換、消費判定を定義する。初期版では独自のネットワーク構築・経路探索は行わない。 | - |
| 魔術定義・登録システム | logics.magic.spell | 呪文の識別情報、属性、消費魔力、発動方式、効果定義などを管理する。呪文データの読み込み・登録・参照を提供し、個々の呪文効果そのものは別途実装する。 | - |
| 戦闘呪文実行システム | logics.magic.combat | 戦闘用呪文の発動要求、対象判定、魔力消費、クールダウン、効果実行を管理する。攻撃・防御・範囲攻撃などの効果を共通の実行方式で扱えるようにする。 | - |
| 錬金システム | logics.magic.alchemy | 錬金レシピの定義・読み込み、素材と触媒の判定、魔力消費、生成結果の計算を提供する。実際の加工機械やGUIは対象外とし、レシピ処理部分を担当する。 | - |
| 防衛戦イベントシステム | logics.warfare | 防衛イベントの開始・進行・終了、ウェーブ管理、敵の出現要求、目標状態、勝敗判定、報酬処理を提供する。敵MOBのAIや個々の攻撃処理は担当しない。 | - |
| 原始粉砕機レシピシステム | logics.recipe.primitivecrusher | 原始粉砕機専用のレシピ定義・読み込み・入力判定・加工時間・生成物計算を行う。 | - |
| 原始高炉レシピシステム | logics.recipe.primitiveblastfurnace | 原始高炉専用の製錬レシピを管理する。投入素材・燃料・加工時間・生成物を判定する。 | - |
| 鋳造レシピシステム | logics.recipe.casting | 鋳型・溶融金属などの条件を判定し、鋳造結果を生成する。 | - |
| 魔術反応炉レシピシステム | logics.recipe.arcanereactor | 魔力エネルギーと素材を使用する反応レシピを管理する。必要魔力量・反応時間・生成物を定義する。 | - |
| 錬金作業台レシピシステム | logics.magic.alchemy.stand | 錬金作業台専用の素材・試薬・触媒の組み合わせと生成結果を管理する。 | - |
| 錬金釜レシピシステム | logics.magic.alchemy.cauldron | 錬金釜専用の加熱条件・素材・試薬・処理時間・生成結果を管理する。 | - |
| 具現化祭壇レシピシステム | logics.magic.alchemy.manifestation | アイテムの核や抜け殻などの組み合わせを判定し、最終生成物を決定する。 | - |

---

# ゲームオブジェクトカタログ

## Item

| ID | 日本語名 | 詳細 | 登録 | Assets | 作業完了したか |
|---|---|---|---|---|---|
| bauxite | ボーキサイト | アルミニウムの原料。鉱石から採取する。 | COMPLETED | COMPLETED | - |
| tin | 錫 | 工業用金属素材。鉱石から採取する。 | COMPLETED | COMPLETED | - |
| zinc | 亜鉛 | 工業用金属素材。鉱石から採取する。 | COMPLETED | COMPLETED | - |
| nickel | ニッケル | 工業用金属素材。鉱石から採取する。 | COMPLETED | TODO | - |
| silver | 銀 | 希少な貴金属素材。 | COMPLETED | TODO | - |
| sulfur_crystal | 硫黄結晶 | 錬金・工業用の基本素材。 | COMPLETED | TODO | - |
| crushed_stone | 砕いた岩石 | 初期粉砕工程で得られる素材。鉱物の抽出にも使用する。 | COMPLETED | COMPLETED | - |
| crusher_hammer| 粉砕ハンマー| 岩石を砕いて機械で処理できるアイテムにするためのアイテム。| COMPLETED| COMPLETED| - |
| steel | 鋼材 | 機械・設備・兵装の製造に使用する基本金属素材。 | TODO | TODO | - |
| copper_plate | 銅板 | 電気・工業設備の製造に使用する加工素材。 | TODO | TODO | - |
| copper_wire | 銅線 | 電気・魔術関連設備の接続部品に使用する。 | TODO | TODO | - |
| aluminum_ingot | アルミニウムインゴット | 軽量な工業用金属素材。 | TODO | TODO | - |
| rubber | ゴム | 機械部品や絶縁部品の製造に使用する。 | TODO | TODO | - |
| ceramic | 工業用セラミック | 耐熱部品や魔術設備の素材に使用する。 | TODO | TODO | - |
| raw_magicanium | 未精製マジカニウム | マジカニウム鉱石から得られる未精製素材。 | TODO | TODO | - |
| iron_plate| 鉄板| 機械部品や構造物の製造に使用する基本的な金属板。| TODO| TODO| -|
| steel_plate| 鋼板| 高強度の機械部品や工業設備の製造に使用する金属板。| TODO| TODO| -|
| steel_frame| 鋼鉄フレーム| 大型機械や工業設備の骨格に使用する構造部品。| TODO| TODO| -|
| electric_motor| 電動モーター| 電力を機械的な動力に変換する部品。| TODO| TODO| -|
| electronic_circuit| 電子回路| 制御装置や電子機器の製造に使用する部品。| TODO| TODO| -|
| advanced_circuit| 高性能電子回路| 高度な工業機械や制御装置に使用する電子部品。| TODO| TODO| -|
| battery_cell| 蓄電セル| 蓄電装置や電気機器の製造に使用する部品。| TODO| TODO| -|
| industrial_glass| 工業用ガラス| タンクや機械の観察窓などに使用する耐久性のあるガラス素材。| TODO| TODO| -|
| polymer_resin| 樹脂素材| 絶縁部品・機械部品・工業製品の製造に使用する素材。| TODO| TODO| -|
| magicanium | マジカニウム | 魔力を保持・利用できる特殊素材。魔力エネルギーの基礎となる。 | TODO | TODO | - |
| magicanium_alloy | マジカニウム合金 | マジカニウムを含む合金。魔術工業設備や兵装の製造に使用する。 | TODO | TODO | - |
| magic_crystal | 魔術結晶 | 魔術的な性質を持つ結晶。魔術媒体や消耗品の素材に使用する。 | TODO | TODO | - |
| arcane_core | 魔術コア | 魔力を安定して保持・利用するための中核部品。 | TODO | TODO | - |
| arcane_circuit | 魔術回路 | 魔力の伝達・制御に使用する回路部品。 | TODO | TODO | - |
| alchemical_reagent | 錬金試薬 | 錬金工程で素材と反応させる基本試薬。 | TODO | TODO | - |
| alchemical_gem | 錬金ジェム | 錬金素材として使用する天然結晶。 | TODO | TODO | - |
| gem_fragment | ジェムの欠片 | ジェムの加工・生成に使用する素材。 | TODO | TODO | - |
| gem_dust | ジェムの粉 | 錬金やジェム加工に使用する粉末素材。 | TODO | TODO | - |
| alchemical_crystal | 錬金結晶 | 錬金工程で生成される中間素材。 | TODO | TODO | - |
| magic_staff | 魔術の杖 | 魔術を発動する基本媒体。選択した呪文の発動に使用する。 | TODO | TODO | - |
| spell_book | 魔法の書 | 呪文を記録する装備媒体。Curios等のアクセサリー枠への装着を想定する。 | TODO | TODO | - |
| spell_tablet | 呪文の石板 | 呪文情報が記録された石板。解読・登録することで魔法の書に呪文を記録できる。 | TODO | TODO | - |
| magitech_weapon | 魔術兵装 | 魔力を利用する特殊兵装。魔術コアや魔術回路を組み込んで製造する。 | TODO | TODO | - |
| vts_ar04_rook| VTS-AR04「Rook」| 歩兵向けの標準的な主力銃。扱いやすさと汎用性を重視した銃火器。| TODO| TODO| -|
| vts_sm09_mantis| VTS-SM09「Mantis」| 機動力を重視した近距離戦闘向けの銃火器。| TODO| TODO| -|
| vts_mr12_longbow| VTS-MR12「Longbow」| 中長距離での精密な攻撃を得意とする銃火器。| TODO| TODO| -|
| vts_sg06_bulwark| VTS-SG06「Bulwark」| 近距離での高い瞬間火力を重視した銃火器。| TODO| TODO| -|
| vts_opt02_sightline| VTS-OPT02「Sightline」| 照準性能を変更する光学照準装置。| TODO| TODO| -|
| vts_muz03_whisper| VTS-MUZ03「Whisper」| 銃火器の性能特性を変更する銃口用アタッチメント。| TODO| TODO| -|
| vts_grp01_anchor| VTS-GRP01「Anchor」| 銃火器の操作性を変更するグリップ型アタッチメント。| TODO| TODO| -|
| vts_mag08_carrier| VTS-MAG08「Carrier」| 装備した銃火器の装弾関連性能を変更するマガジン型アタッチメント。| TODO| TODO| -|
| vts_gr01_breaker| VTS-GR01「Breaker」| 範囲攻撃を目的とした投擲型戦闘装備。| TODO| TODO| -|
| vts_gr02_veil| VTS-GR02「Veil」| 視界や戦場の状況に影響を与える投擲型戦闘装備。| TODO| TODO| -|
| infantry_ammunition| 歩兵用弾薬| 歩兵向け銃火器で使用する共通弾薬アイテム。| TODO| TODO| -|
| heavy_ammunition| 大型弾薬| 大型銃火器などで使用する弾薬アイテム。| TODO| TODO| -|
| exf01_aegis| EXF-01「Aegis」| 防御性能と味方の支援能力に優れた専用戦闘キャラクターへ変身する兵装。| TODO| TODO| -|
| exf02_strider| EXF-02「Strider」| 機動力と接近戦能力に優れた専用戦闘キャラクターへ変身する兵装。| TODO| TODO| -|
| exf03_arcanist| EXF-03「Arcanist」| 魔術を利用した攻撃・支援能力に優れた専用戦闘キャラクターへ変身する兵装。| TODO| TODO| -|

## Block

| ID | 日本語名 | 詳細 | 登録 | BlockEntity | 作業完了したか |
|---|---|---|---|---|---|
| bauxite_ore | ボーキサイト鉱石 | 鉄ピッケル以上で採掘可能。ボーキサイトをドロップする。 | COMPLETED | - | - |
| nickel_ore | ニッケル鉱石 | 鉄ピッケル以上で採掘可能。ニッケルをドロップする。 | COMPLETED | - | - |
| sulfur_ore | 硫黄鉱石 | 鉄ピッケル以上で採掘可能。硫黄結晶をドロップする。 | COMPLETED | - | - |
| magicanium_ore | マジカニウム鉱石 | マジカニウムの原料を採掘できる特殊鉱石。 | TODO | - | - |
| compacted_soil | 固めた土 | 原始的なマルチブロック設備の基礎フレームとして使用する。 | TODO | - | - |
| base_casing | 基本筐体 | 初期工業設備の構造材。マルチブロック構造の外装にも使用する。 | TODO | - | - |
| arcane_casing | 魔術筐体 | 魔力を扱う工業設備の構造材。 | TODO | - | - |
| primitive_crusher | 原始粉砕機 | 鉱石や石材を粉砕する初期加工設備。専用レシピを使用する。 | TODO | TODO | - |
| primitive_blast_furnace | 原始高炉 | 燃焼熱を利用して鉱石や金属素材を製錬する初期設備。専用レシピを使用する。 | TODO | TODO | - |
| electric_furnace| 電気炉| 電力を使用して金属や素材を高温加工する工業機械。| TODO| TODO| -|
| industrial_crusher| 工業用粉砕機| 鉱石や素材を粉砕し、粉末・破砕物を生産する工業機械。| TODO| TODO| -|
| industrial_mixer| 工業用混合機| 複数の粉末・液体・素材を混合し、複合素材を生産する工業機械。| TODO| TODO| -|
| chemical_reactor| 化学反応槽| 複数の原料を反応させ、化学素材や特殊な中間素材を生産する工業機械。| TODO| TODO| -|
| industrial_assembler| 工業用組立機| 複数の部品を組み合わせ、機械部品や完成品を生産する工業機械。| TODO| TODO| -|
| precision_machine| 精密加工機| 金属や電子部品などを精密加工し、高度な機械部品を生産する工業機械。| TODO| TODO| -|
| combusion_generator| 小型燃焼発電機| 序盤の簡易電力。また調理台にもなったり、寒い場所での暖を取ることもできる万能ブロック。| TODO| TODO| -|
| thermal_burner | 火力燃焼器 | 燃料を燃焼させ、火力ボイラーへ熱エネルギーを供給する。 | COMPLETED | COMPLETED | IN_PROGRESS |
| thermal_boiler | 火力ボイラー | 水を加熱して蒸気を生成・貯蔵し、蒸気タービンへ供給する。 | COMPLETED | COMPLETED | IN_PROGRESS |
| steam_turbine | 蒸気タービン | 蒸気を消費して回転動力を生成し、電磁誘導発電機へ伝達する。 | COMPLETED | COMPLETED | IN_PROGRESS|
| electric_generator | 電磁誘導発電機 | 回転動力を電磁誘導によって電力へ変換し、外部へFEを供給する。 | COMPLETED| COMPLETED| IN_PROGRESS|
| energy_extract_block| エネルギー搬出装置| マルチブロック専用ブロック。エネルギーを決まった方向へ搬出する装置。<br/>主に発電機で使われる。| COMPLETED| COMPLETED | IN_PROGRESS |
| monitoring_supplier| モニタリング供給装置| マルチブロック専用ブロック。内部の情報を全てここで管理する。| TODO| TODO| - |
| industrial_battery| 工業用蓄電装置| 電力を蓄積し、必要に応じて電力を供給する装置。| TODO| TODO| -|
| industrial_tank| 工業用タンク| 液体・化学物質などを保管する装置。| TODO| TODO| -|
| industrial_control_panel| 工業用制御盤| 接続された工業設備の状態確認や制御を行う装置。| TODO| TODO| -|
| casting_table | 鋳造台 | 溶融金属を型に流し込み、金属素材を製造する。専用レシピを使用する。 | TODO | TODO | - |
| arcane_reactor | 魔術反応炉 | 魔力エネルギーを利用して素材を処理する魔術工業設備。 | TODO | TODO | - |
| arcane_workbench | 魔術作業台 | 魔術関連の素材や装備品を製造する設備。 | TODO | TODO | - |
| spell_inscription_table | 呪文刻印台 | 呪文の石板を読み込み、魔法の書への呪文登録・削除・置換を行う。 | TODO | TODO | - |
| alchemy_stand | 錬金作業台 | 錬金素材を組み合わせ、錬金結晶などを生成する。専用レシピを使用する。 | TODO | TODO | - |
| alchemy_cauldron | 錬金釜 | 錬金結晶・試薬・素材を加熱して別の素材へ変換する。専用レシピを使用する。 | TODO | TODO | - |
| manifestation_altar | 具現化祭壇 | 錬金工程で生成した素材を組み合わせ、最終的なアイテムを生成する。専用レシピを使用する。 | TODO | TODO | - |
| gem_infusion_table | 宝石付与台 | ジェムの能力を装備品に付与・解除する。 | TODO | TODO | - |
| battle_beacon | 防衛ビーコン | 防衛戦イベントを開始するための設備。 | TODO | TODO | - |
| defense_core | 防衛コア | 防衛対象となる重要設備。耐久値や防衛イベントの状態を保持する。 | TODO | TODO | - |

## MultiBlock
| 分野| ID | 日本語名 | 仕様 | 構造Json登録 | 実装 |
|-----|---------------------|------------|--------------------------------------------------------------------------|--------------|------|
| 工業| thermal_plant| 火力発電所 | ボイラーに可燃物を入れると水蒸気管が沸騰し、内部のタービンを回してその運動をFEに変換する | TODO| IN_PROGRESS |
| 工業| hydration_plant| 水力発電所| 水流を使って内部の水力タービンを回し、その回転運動をFEに変換する| TODO| TODO|
| 工業| nuclear_plant| 原子力発電所| 核燃料棒を使って水を沸騰させ、その水蒸気で内部タービンを回し、その回転運動をFEに変換する| TODO| TODO|

## Entity

| ID | 日本語名 | ステータス | 挙動 | Assets | 作業完了したか |
|---|---|---|---|---|---|
| magic_wyvern | 魔術ワイバーン | HP: 1000 / 攻撃力: 6 / MP: 500 | プレイヤーを攻撃する大型モンスター。噛みつき・テールスイング・火炎呪文・氷結呪文・雷呪文を使用する。 | IN_PROGRESS | - |

## Fluid

| ID | 日本語名 | 特殊な挙動 | Assets | 作業完了したか |
|---|---|---|---|---|
| steam| 蒸気 | 水を熱して気体に近い状態にした高エネルギー流体。| TODO| - |
| liquid_magicanium | 液体マジカニウム | 魔力を含む液体。魔術反応炉などの素材として利用する。通常の液体として流動する。 | TODO | - |
| alchemical_solution | 錬金溶液 | 錬金工程で使用する特殊溶液。錬金設備で素材と反応する。 | TODO | - |