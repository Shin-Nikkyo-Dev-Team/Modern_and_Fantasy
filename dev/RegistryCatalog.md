# Modern and Fantasy - Game Object Registry Catalog

> メンバー向け作業資料 / Draft
> 対象：Minecraft Forge 1.20.1 / Modern and Fantasy
> 目的：登録するItemやBlockなどのゲームオブジェクトの登録状況を一目でわかるようにする。

---

## 1.カタログについて
このカタログは、Modern and Fantasyに出てくる全てのゲームオブジェクトの登録状況を一覧で閲覧できるようにしたもの。
ゲームオブジェクト別に表が違う。

### Kotlin登録メンバーに依頼する作業

- カタログに記載されたItem・Block・Fluid・BlockEntity・Entity等の登録
- 登録名、表示名、アイコン、基本プロパティ等の定義
- 登録済みかどうかのステータス更新
- 不明点や重複、実装先が不明な項目の報告

---

## 2. ステータス規則

| 表記 | 意味 |
|---|---|
| `TODO` | 未登録・未着手 |
| `IN_PROGRESS` | 登録作業中 |
| `COMPLETED` | ゲームオブジェクト登録完了 |
| `REVIEW` | 分類・実装先・仕様の確認が必要(実装列でのみ使用可能) |

### Item列の説明

| 列 | 内容 |
|---|---|
| 分野 | 工業系列、戦闘系列、魔術系列、探索系列のどれか|
| ID | 登録するゲームオブジェクトのID |
| 日本語名 | 日本語表記のゲームオブジェクトの名前|
| 詳細| 細かい詳細について|
| 登録状況 | 登録作業ステータス |
| 内部実装状況 | ロジックの実装作業|
| Assets| リソースやデータなどのアセットが全て揃ったかどうか。|

---

# ゲームオブジェクトカタログ

## Item
| 分野 | ID | 日本語名 | 詳細 | 登録状況 | 内部ロジック実装 | Assets |
|---|---|---|---|---|---|---|
| 工業|bauxite|ボーキサイト|アルミニウムの原料|COMPLETED|-|COMPLETED|
| 工業|tin|錫|砕いた岩石からの溶鉱処理で採取|COMPLETED|-|COMPLETED|
| 工業|zinc|亜鉛|砕いた岩石からの溶鉱処理で採取|COMPLETED|-|COMPLETED|
| 工業|lead|鉛|砕いた岩石からの溶鉱処理で採取|COMPLETED|-|TODO|
| 工業|nickel|ニッケル|砕いた岩石からの溶鉱処理または鉱床で採取|COMPLETED|-|TODO|
| 工業|silver|銀|貴金属系列 -> 希少鉱床|COMPLETED|-|TODO|
| 工業|limestone|石灰石|石灰石ブロックから採取|TODO|-|TODO|
| 工業|sulfur_crystal|硫黄結晶|-|COMPLETED|-|TODO|
| 工業|graphite|黒鉛|炭素としての材料・電池材料 |TODO|-|TODO|
| 工業|natural_fiber|天然繊維|-|TODO|-|TODO|
| 工業|scrap_metal|金属スクラップ|-|TODO|-|TODO|
| 工業|crushed_stone|砕いた岩石|「砕いた岩石からの溶鉱処理」で取得する鉱石の材料元、石をハンマーで砕くと採取|COMPLETED|-|COMPLETED|
| 工業|crushed_hammer|粉砕ハンマー|作業台もしくはクラフトインベントリでのレシピで使用する粉砕用クラフトアイテム。耐久値2500を保有し、2500回の加工ができる|COMPLETED|COMPLETED|COMPLETED|
| 工業|silica_sand|珪砂|砂・砂岩からの溶鉱処理で採取|TODO|-|TODO|
| 工業|halite|岩塩|鉱床で採取|COMPLETED|-|TODO|
| 工業|phosphorus|リン|砕いた岩石からの溶鉱処理で採取|COMPLETED|-|TODO|
| 工業|manganese|マンガン|鋼材・合金材料、砕いた岩石からの溶鉱処理で採取|COMPLETED|-|TODO|
| 工業|chromium|クロム|ステンレス鋼の材料、砕いた岩石からの溶鉱処理で採取|COMPLETED|-|TODO|
| 工業|tungsten|タングステン|砕いた岩石からの溶鉱処理または鉱床で採取|COMPLETED|-|TODO|
| 工業|cobalt|コバルト|砕いた岩石からの溶鉱処理または鉱床で採取|COMPLETED|-|TODO|
| 工業|lithium|リチウム|砕いた岩石からの溶鉱処理または鉱床で採取|COMPLETED|-|TODO|
| 工業|titanium|チタン|砕いた岩石からの溶鉱処理または鉱床で採取|COMPLETED|-|TODO|
| 工業|platinum|プラチナ|砕いた岩石からの溶鉱処理または希少鉱床から採取|COMPLETED|-|TODO|
| 工業|magnesium|マグネシウム|砕いた岩石からの溶鉱処理で採取|COMPLETED|-|TODO|
| 工業|ulanium|ウラン|このアイテムを保有時放射能ダメージ(防護服一式着用又は放射線ダメージ一時無効魔術でダメージ回避)|COMPLETED|TODO|COMPLETED|
| 工業|biomass_chips|バイオマスチップ|-|TODO|-|TODO|
| 工業|uranium_nuclear_fuel_rods|ウラン核燃料棒|このアイテムを保有時放射能ダメージ(防護服一式着用又は放射線ダメージ一時無効魔術でダメージ回避)|TODO|TODO|TODO|
| 工業|biomass_fuel|バイオマス燃料|-|TODO|-|TODO|
| 工業|lithium_ion_battery|リチウムイオン電池|-|TODO|-|TODO|
| 工業|steel|鋼材|-|TODO|-|TODO|
| 工業|copper_plate|銅板|-|TODO|-|TODO|
| 工業|copper_rod|銅棒|-|TODO|-|TODO|
| 工業|copper_wire|銅線|-|TODO|-|TODO|
| 工業|alminum_ingot|アルミニウムインゴット|-|TODO|-|TODO|
| 工業|alminum_plate|アルミニウム板|-|TODO|-|TODO|
| 工業|alminum_rod|アルミニウム棒|-|TODO|-|TODO|
| 工業|tin_ingot|錫インゴット|-|TODO|-|TODO|
| 工業|tin_plate|錫板|-|TODO|-|TODO|
| 工業|zinc_ingot|亜鉛インゴット|-|TODO|-|TODO|
| 工業|zinc_plate|亜鉛板|-|TODO|-|TODO|
| 工業|lead_ingot|鉛インゴット|-|TODO|-|TODO|
| 工業|lead_plate|鉛板|-|TODO|-|TODO|
| 工業|nickel_ingot|ニッケルインゴット|-|TODO|-|TODO|
| 工業|nickel_plate|ニッケル板|-|TODO|-|TODO|
| 工業|alminum_alloy_plate|アルミ合金板|-|TODO|-|TODO|
| 工業|steel_alloy_plate|鋼合金板|-|TODO|-|TODO|
| 工業|magicanium_alloy_plate|マジカニウム合金板|-|TODO|-|TODO|
| 工業|ceramic|工業用セラミック|-|TODO|-|TODO|
| 工業|rubber|ゴム|-|TODO|-|TODO|
| 工業|super_empla|スーパーエンプラ|-|TODO|-|TODO|
| 工業|silicone_rubber|シリコンゴム|-|TODO|-|TODO|
| 工業|early_arroy|初期合金|-|TODO|-|TODO|
| 工業|medium_arroy_steel|中期合金|-|TODO|-|TODO|
| 工業|end_arroy|終期合金|-|TODO|-|TODO|
| 工業|ferrolite_alloy|フェロライト合金|-|TODO|-|TODO|
| 工業|calminite_alloy|カルミナイト合金|-|TODO|-|TODO|
| 工業|elastine_alloy|エラスティン合金|-|TODO|-|TODO|
| 工業|thermonium_alloy|サーモニウム合金|-|TODO|-|TODO|
| 工業|tungstenite_alloy|タングステライト合金|-|TODO|-|TODO|
| 工業|magnesite_alloy|マグネサイト合金|-|TODO|-|TODO|
| 工業|ordinite_alloy|オルディナイト鉱石|-|TODO|-|TODO|
| 工業|xenochrome_alloy|ゼノクロム合金|-|TODO|-|TODO|
| 工業|artemis_arroy|アルテミス合金|保有時固定ダメージ(防具貫通)、周期毎にハート1個ぶん削れる|TODO|-|TODO|
| 工業|screw|ねじ|-|TODO|-|TODO|
| 工業|gear|歯車|-|TODO|-|TODO|
| 工業|industrial_springs|インダストリアルスプリング|-|TODO|-|TODO|
| 工業|drive_belt|ドライブベルト|-|TODO|-|TODO|
| 工業|motor|モーター|-|TODO|-|TODO|
| 工業|precision_chip|プレシジョンチップ|精密処理チップ|TODO|-|TODO|
| 工業|drive_unit|ドライブユニット|回路ユニット|TODO|-|TODO|
| 工業|rotary_unit|ロータリーユニット|回転ユニット|TODO|-|TODO|
| 工業|servo_unit|サーボユニット|-|TODO|-|TODO|
| 工業|flow_regulator|フローレギュレーター|流量調整弁|TODO|-|TODO|
| 工業|power_converter|パワーコンバーター|変圧器|TODO|-|TODO|
| 工業|voltage_cell|ボルテージセル|電圧セル|TODO|-|TODO|
| 工業|circuit_relay|サーキットリレー|回路制御器|TODO|-|TODO|
| 工業|agent_controll_board|エージェント制御ボード|エージェントロボット用マザーボード|TODO|-|TODO|
| 工業|agent_memory_module|エージェントメモリモジュール|エージェントロボット用メモリモジュール|TODO|-|TODO|
| 工業|natural_processor|ニューラルプロセッサー|CPU|TODO|-|TODO|
| 工業|sensor_array|センサーアレイ|汎用センサー|TODO|-|TODO|
| 工業|thermoflux|サーモフラックス|水冷装置|TODO|-|TODO|
| 工業|filter_cartridge|フィルターカートリッジ|フィルター|TODO|-|TODO|
| 工業|infrastructure_repair_kit|インフラリペアキット|インフラ復旧ツール|TODO|-|TODO|
| 工業|induction_coil|インダクションコイル|コイル|TODO|-|TODO|
| 工業|hydro_actuator|ハイドロアクチュエーター|流体圧力調節器|TODO|-|TODO|
| 工業|optical_unit|オプティカルユニット|カメラ|TODO|-|TODO|
| 工業|gearbox|ギアボックス|-|TODO|-|TODO|
| 工業|thermal_insulator|サーマルインシュレーター|熱伝達遮断部品|TODO|-|TODO|
| 工業|pneumatic_valve|ニューマティックバルブ|流路制御装置|TODO|-|TODO|
| 工業|soybean|大豆|MF独自農産物|TODO|TODO|TODO|
| 工業|cucumber|きゅうり|MF独自農産物|TODO|TODO|TODO|
| 工業|green_onion|ネギ|MF独自農産物|TODO|TODO|TODO|
| 工業|okra|オクラ|MF独自農産物|TODO|TODO|TODO|
| 工業|sweet_potato|サツマイモ|MF独自農産物|TODO|TODO|TODO|
| 工業|mandarin_orange|みかん|MF独自農産物|TODO|TODO|TODO|
| 工業|grape|ぶどう|MF独自農産物|TODO|TODO|TODO|
| 工業|peach|桃|MF独自農産物|TODO|TODO|TODO|
| 工業|potato_starch|片栗粉|食品加工素材|TODO|TODO|TODO|
| 工業|mochi|もち|加工食品|TODO|TODO|TODO|
| 工業|sausage|ソーセージ|畜産加工食品|TODO|TODO|TODO|
| 工業|prosciutto|生ハム|畜産加工食品|TODO|TODO|TODO|
| 工業|buri|ぶり|水産食品|TODO|TODO|TODO|
| 工業|sea_bream|鯛|水産食品|TODO|TODO|TODO|
| 工業|nigiri_sushi|握り寿司|加工食品|TODO|TODO|TODO|
| 工業|gunkan_sushi|軍艦巻き|加工食品|TODO|TODO|TODO|
| 工業|roast_beef|ローストビーフ|加工食品|TODO|TODO|TODO|
| 工業|onigiri|おにぎり|加工食品|TODO|TODO|TODO|
| 工業|tamagoyaki|卵焼き|加工食品|TODO|TODO|TODO|
| 工業|pilaf|ピラフ|加工食品|TODO|TODO|TODO|
| 工業|curry|カレー|加工食品|TODO|TODO|TODO|
| 工業|ramen|ラーメン|加工食品|TODO|TODO|TODO|
| 工業|natto|納豆|発酵食品|TODO|TODO|TODO|
| 工業|bakudan_don|ばくだん丼|加工食品|TODO|TODO|TODO|
| 工業|retort_curry|レトルトカレー|保存食品|TODO|TODO|TODO|
| 工業|retort_mixed_rice|レトルト五目飯|保存食品|TODO|TODO|TODO|
| 工業|jam|ジャム|保存食品|TODO|TODO|TODO|
| 工業|hardtack|乾パン|保存食品|TODO|TODO|TODO|
| 工業|bottled_water|天然水|飲料水|TODO|TODO|TODO|
| 工業|cola|コーラ|飲料|TODO|TODO|TODO|
| 工業|soda|ソーダ|飲料|TODO|TODO|TODO|
| 工業|tea|お茶|飲料|TODO|TODO|TODO|
| 工業|backpack|バックパック|収納用品|TODO|TODO|TODO|
| 工業|soy_milk|豆乳|大豆加工品|TODO|TODO|TODO|
| 工業|tofu|豆腐|大豆加工品|TODO|TODO|TODO|
| 工業|miso|味噌|発酵食品|TODO|TODO|TODO|
| 工業|soy_sauce|醤油|調味料|TODO|TODO|TODO|
| 工業|tea_leaves|茶葉|飲料原料|TODO|TODO|TODO|
| 工業|retort_pouch|レトルトパウチ|食品包装素材|TODO|TODO|TODO|
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 戦闘|c4|C4爆弾|右クリックで投げることが出来る。投げた場合、三秒後に起爆して全エンティティに爆破ダメージを与える。|TODO|TODO|TODO|
| 戦闘|transceiver|トランシーバー|-|TODO|-|TODO|
| 戦闘|military_rations|軍用補給レーション|開封すると満腹度が6回復する。隠し満腹度回復は4。|TODO|TODO|TODO|
| 戦闘|military_recovery_kit|軍用回復キット|右クリックで使用。長押しし続けると三秒後から徐々にハートを半分ずつ回復する。<br>耐久値は1000あり、耐久値が0になると消える|TODO|TODO|TODO|

## Block
| 分野 | ID | 日本語名 | 詳細 | 登録状況 | BlockEntity実装 | Assets |
|---|---|---|---|---|---|---|
| 工業|compacted_soil|固めた土|土を2つクラフトすることで使用できる。マルチブロックフレーム系列のブロック。|TODO|TODO|TODO|
| 工業|nickel_ore|ニッケル鉱石|破壊すると鉱物を3~6つドロップ。それ以外は出ない。鉄ピッケル以上を要求。|COMPLETED|IN_PROGRESS|TODO|
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 工業|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||
| 魔術|||||||