# Modern and Fantasy-Game Object Registry Catalog

> メンバー向け作業資料 / Draft
> 対象：Minecraft Forge 1.20./ Modern and Fantasy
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
| 工業|early_alloy|初期合金|-|TODO|-|TODO|
| 工業|medium_alloy_steel|中期合金|-|TODO|-|TODO|
| 工業|end_alloy|終期合金|-|TODO|-|TODO|
| 工業|ferrolite_alloy|フェロライト合金|-|TODO|-|TODO|
| 工業|calminite_alloy|カルミナイト合金|-|TODO|-|TODO|
| 工業|elastine_alloy|エラスティン合金|-|TODO|-|TODO|
| 工業|thermonium_alloy|サーモニウム合金|-|TODO|-|TODO|
| 工業|tungstenite_alloy|タングステライト合金|-|TODO|-|TODO|
| 工業|magnesite_alloy|マグネサイト合金|-|TODO|-|TODO|
| 工業|ordinite_alloy|オルディナイト鉱石|-|TODO|-|TODO|
| 工業|xenochrome_alloy|ゼノクロム合金|-|TODO|-|TODO|
| 工業|artemis_alloy|アルテミス合金|保有時固定ダメージ(防具貫通)、周期毎にハート1個ぶん削れる|TODO|-|TODO|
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
| 工業|soybean|大豆|-|TODO|TODO|TODO|
| 工業|cucumber|きゅうり|-|TODO|TODO|TODO|
| 工業|green_onion|ネギ|-|TODO|TODO|TODO|
| 工業|okra|オクラ|-|TODO|TODO|TODO|
| 工業|sweet_potato|サツマイモ|-|TODO|TODO|TODO|
| 工業|mandarin_orange|みかん|-|TODO|TODO|TODO|
| 工業|grape|ぶどう|-|TODO|TODO|TODO|
| 工業|peach|桃|-|TODO|TODO|TODO|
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
| 工業|compacted_soil|固めた土|土を2つクラフトして作成する。原始的なマルチブロック設備の基礎フレームとして使用する。|TODO|-|TODO|
| 工業|base_casing|基本筐体|初期のマルチブロック機械の壁・外装として使用する基本筐体。|TODO|-|TODO|
| 工業|concrete_casing|コンクリート筐体|コンクリートを主体とした筐体。中規模設備の壁・外装として使用する。|TODO|-|TODO|
| 工業|medium_alloy_casing|中期鋼筐体|中期合金を使用した筐体。高温・高圧を扱う設備の構造材として使用する。|TODO|-|TODO|
| 工業|ordinite_alloy_casing|オルディナイトケーシング|オルディナイト合金を使用した高性能筐体。高度な工業設備の構造材として使用する。|TODO|-|TODO|
| 工業|artemis_alloy_casing|アルテミスケーシング|アルテミス合金を使用した最上位筐体。特殊なエネルギー環境に耐える。所持時の特殊ダメージ効果は別途仕様を定義する。|TODO|-|TODO|
| 工業|machine_input_port|機械入力ポート|マルチブロック機械に素材・流体などを入力するための接続部品。対応する機械の構造に組み込んで使用する。|TODO|TODO|TODO|
| 工業|machine_output_port |機械出力ポート |マルチブロック機械から製品・流体などを出力するための接続部品。対応する機械の構造に組み込んで使用する。 |TODO|TODO|TODO|
| 工業|machine_access_port |機械アクセス端子 |マルチブロック機械のGUIや設定画面にアクセスするための端子。 |TODO|TODO|TODO|
| 工業|energy_wire_connector |エネルギーワイヤー接続点 |外部ワイヤーを機械・発電設備・蓄電設備などに接続するための端子。ケーブル自体はBlockとして登録しない。 |REVIEW|REVIEW|REVIEW|
| 工業|energy_input_port |エネルギー入力端子 |機械や設備へエネルギーを入力する接続部品。エネルギーシステムとの接続を担当する。 |REVIEW|REVIEW|REVIEW|
| 工業|energy_output_port |エネルギー出力端子 |機械や設備からエネルギーを出力する接続部品。エネルギーシステムとの接続を担当する。 |REVIEW|REVIEW|REVIEW|
| 工業|fluid_pipe |工業用パイプ |流体を輸送するための基本パイプ。接続方向や流体の流れを管理する。 |TODO|TODO|TODO|
| 工業|reinforced_fluid_pipe |強化パイプ |高圧・高温など、通常のパイプでは扱えない流体を輸送するための強化パイプ。 |TODO|TODO|TODO|
| 工業|fluid_tank |工業用タンク |液体・気体などの流体を貯蔵する設備。容量や流体情報を保持する。 |TODO|TODO|TODO|
| 工業|fluid_pump |工業用ポンプ |タンクや配管から流体を吸い上げ、接続先へ輸送する。 |TODO|TODO|TODO|
| 工業|fluid_valve |工業用バルブ |配管内の流体の流れを制御する。開閉状態を切り替えられる。 |TODO|TODO|TODO|
| 工業|fluid_filter |工業用流体フィルター |流体を種類や性質に応じて選別する。対応する流体処理設備に組み込んで使用する。 |TODO|TODO|TODO|
| 工業|fluid_distributor |流体分配器 |入力された流体を複数の接続先へ分配する。分配方法は設定可能とする。 |TODO|TODO|TODO|
| 工業|fluid_meter |流量計 |配管を流れる流体の量を測定する。測定結果をGUIや制御設備へ出力する。 |TODO|TODO|TODO|
| 工業|nickel_ore |ニッケル鉱石 |鉄ピッケル以上を要求。破壊時はニッケルを2〜4個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|bauxite_ore |ボーキサイト鉱石 |鉄ピッケル以上を要求。破壊時はボーキサイトを3〜4個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|cobalt_ore |コバルト鉱石 |鉄ピッケル以上を要求。破壊時はコバルトを2〜4個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|halite_ore |岩塩鉱石 |鉄ピッケル以上を要求。破壊時は岩塩を4〜6個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|lithium_ore |リチウム鉱石 |鉄ピッケル以上を要求。破壊時はリチウムを2〜3個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|platinum_ore |白金鉱石 |ダイヤモンドピッケル以上を要求。破壊時は白金を1〜2個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|sulfur_ore |硫黄鉱石 |鉄ピッケル以上を要求。破壊時は硫黄を4〜6個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|titanium_ore |チタン鉱石 |鉄ピッケル以上を要求。破壊時はチタンを3〜5個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|tungsten_ore |タングステン鉱石 |ダイヤモンドピッケル以上を要求。破壊時はタングステンを2〜4個ランダムで落とす。 |COMPLETED|-|TODO|
| 工業|uranium_ore |ウラン鉱石 |鉄ピッケル以上を要求。破壊時はウランを1〜2個ランダムで落とす。周囲のMOB・プレイヤーに放射線ダメージを与える。防護服一式または放射線ダメージ一時無効魔術で防御可能。 |COMPLETED|-|TODO|
| 工業|primitive_crusher |原始粉砕機 |鉱石や石材を粉砕する初期加工設備。人力などの原始的な動力で稼働する。 |TODO|TODO|TODO|
| 工業|primitive_blast_furnace |原始高炉 |鉱石や金属素材を高温で処理する初期製錬設備。燃焼熱を利用する。 |TODO|TODO|TODO|
| 工業|primitive_melting_furnace |原始溶解炉 |金属素材を溶解する初期設備。鋳造や合金製造の前段階で使用する。 |TODO|TODO|TODO|
| 工業|casting_table |鋳造台 |溶融金属を型に流し込み、インゴットなどの金属素材を製造する。 |TODO|TODO|TODO|
| 工業|primitive_metal_press |原始金属加工機 |金属素材を圧延・成形する初期加工設備。手動または簡易動力で稼働する。 |TODO|TODO|TODO|
| 工業|charcoal_furnace |炭焼き炉 |木材などから木炭を製造する。原始工業の燃料供給設備として使用する。 |TODO|TODO|TODO|
| 工業|power_generator |発電装置 |発電機マルチブロックに必要なMasterBlock。燃料などを利用して電力を生成する。 |TODO|TODO|TODO|
| 工業|electric_motor |電動機 |電力を機械的な動力へ変換する。対応する機械設備の駆動に使用する。 |TODO|TODO|TODO|
| 工業|power_transformer |電気変圧器 |電力の電圧を変換する。異なる電圧規格の設備間を接続するために使用する。 |TODO|TODO|TODO|
| 工業|power_storage |電力ストレージ |電力を蓄積・放出する設備。蓄電量や入出力情報を保持する。 |TODO|TODO|TODO|
| 工業|power_switch |電力スイッチ |エネルギー接続を開閉し、設備への電力供給を制御する。 |TODO|TODO|TODO|
| 工業|power_meter |電力計 |電力の入出力量や消費量を測定する。 |TODO|TODO|TODO|
| 工業|electric_furnace |電気炉 |電力を利用して素材を加熱・製錬する。原始的な燃焼設備より高い温度制御性能を持つ。 |TODO|TODO|TODO|
| 工業|electric_grinder |電動粉砕機 |電動機を利用して鉱石や素材を粉砕する。原始粉砕機より高い処理能力を持つ。 |TODO|TODO|TODO|
| 工業|electric_press |電動プレス機 |電力を利用して金属素材を圧延・成形する。 |TODO|TODO|TODO|
| 工業|industrial_control_panel |工業用制御盤 |接続された機械・電力設備の稼働状態を監視・制御する。 |TODO|TODO|TODO|
| 工業|steam_boiler  |蒸気ボイラー |水を加熱して蒸気を生成する。蒸気機械工業の基礎設備。 |TODO|TODO|TODO|
| 工業|steam_engine  |蒸気機関 |蒸気の圧力を機械的な動力へ変換する。大型機械の駆動に使用する。 |TODO|TODO|TODO|
| 工業|steam_turbine |蒸気タービン |高圧蒸気を利用して回転動力を得る。発電設備や大型動力設備に使用する。 |TODO|TODO|TODO|
| 工業|heat_exchanger |熱交換機 |周囲や接続設備から熱を受け取り、別の流体・設備へ熱を移動させる。 |TODO|TODO|TODO|
| 工業|industrial_compressor |工業用圧縮機 |気体を圧縮し、高圧状態で貯蔵・輸送できるようにする。 |TODO|TODO|TODO|
| 工業|steam_tank |蒸気タンク |蒸気を貯蔵するための専用タンク。圧力情報を保持する。 |TODO|TODO|TODO|
| 工業|pressure_regulator |圧力調整器 |配管や設備へ供給する蒸気・気体の圧力を調整する。 |TODO|TODO|TODO|
| 工業|industrial_cooler |工業用冷却装置 |設備や流体を冷却する。熱管理が必要な工業設備に使用する。 |TODO|TODO|TODO|
| 工業|chemical_reactor |化学反応槽 |複数の素材・流体を化学反応させ、別の物質を製造する。 |TODO|TODO|TODO|
| 工業|chemical_mixer |化学混合機 |複数の流体や素材を混合する。化学反応の前処理にも使用する。 |TODO|TODO|TODO|
| 工業|distillation_tower |蒸留塔 |混合流体を沸点などの性質に応じて分離・精製する。 |TODO|TODO|TODO|
| 工業|electrolyzer |電解装置 |電力を利用して物質を電気分解する。化学素材や工業用ガスの製造に使用する。 |TODO|TODO|TODO|
| 工業|chemical_separator |化学分離装置 |混合物を構成物質ごとに分離する。 |TODO|TODO|TODO|
| 工業|industrial_dryer |工業用乾燥機 |素材や製品から水分・溶媒などを除去する。 |TODO|TODO|TODO|
| 工業|gas_tank |工業用ガスタンク |工業用ガスを貯蔵する。ガスの種類・容量・圧力を管理する。 |TODO|TODO|TODO|
| 工業|chemical_filter |化学フィルター |化学物質や不純物を除去する。流体の精製工程で使用する。 |TODO|TODO|TODO|
| 工業|high_temperature_casing |高温耐圧筐体 |高温・高圧の環境に耐える特殊筐体。高度な加熱・反応設備の構造材として使用する。 |TODO|-|TODO|
| 工業|thermal_insulator |工業用断熱材 |熱の移動を抑えるブロック。高温設備の周囲や熱管理設備に使用する。 |TODO|-|TODO|
| 工業|refractory_block |耐火ブロック |極めて高い温度に耐える構造材。高温炉や溶解設備の内部に使用する。 |TODO|-|TODO|
| 工業|high_pressure_pipe |高圧流体パイプ |高圧・高温の流体を安全に輸送するための上位配管。 |TODO|TODO|TODO|
| 工業|industrial_alloy_furnace |高性能合金炉 |高温処理によって特殊合金を製造する。通常の製錬設備より高度な温度制御を必要とする。 |TODO|TODO|TODO|
| 工業|vacuum_furnace |真空炉 |内部を低圧・真空状態にして素材を高温処理する。酸化を抑えた素材製造に使用する。 |TODO|TODO|TODO|
| 工業|industrial_quenching_tank |工業用焼入れ槽 |加熱された金属素材を急冷し、素材の性質を変化させる。 |TODO|TODO|TODO|
| 工業|industrial_heat_treatment_furnace |熱処理炉 |金属素材を一定の温度・時間で加熱し、素材特性を調整する。 |TODO|TODO|TODO|
| 工業|precision_workbench |精密加工台 |高精度な部品や電子部品を製造するための加工設備。 |TODO|TODO|TODO|
| 工業|precision_assembler |精密組立機 |複数の精密部品を組み合わせ、高度な機械・電子部品を製造する。 |TODO|TODO|TODO|
| 工業|semiconductor_fabricator |半導体製造装置 |半導体素材や電子部品を製造するための精密設備。 |TODO|TODO|TODO|
| 工業|circuit_board_fabricator |回路基板製造装置 |電子回路基板を製造する。電子制御機器や高度な機械の製造に使用する。 |TODO|TODO|TODO|
| 工業|laser_engraver |レーザー加工機 |レーザーを利用して素材を高精度に加工する。 |TODO|TODO|TODO|
| 工業|cleanroom_filter |クリーンルームフィルター |精密製造設備の周囲に設置し、空気中の微粒子や不純物を除去する。 |TODO|TODO|TODO|
| 工業|industrial_sensor |工業用センサー |温度・圧力・流量・電力などの設備情報を測定する。 |TODO|TODO|TODO|
| 工業|industrial_terminal |工業用端末 |接続された設備の情報表示・設定・遠隔操作を行う。 |TODO|TODO|TODO|
| 工業|industrial_warning_lamp |工業用警告灯 |設備の異常・警告・稼働状態を光で表示する。 |TODO|TODO|TODO|
| 工業|radiation_shield |放射線遮蔽ブロック |放射線の影響を軽減するための特殊ブロック。原子力設備の周囲に設置する。 |TODO|-|TODO|
| 工業|nuclear_reactor_controller |原子炉制御装置 |原子炉マルチブロックのMasterBlock。反応状態・出力・安全状態を管理する。 |TODO|TODO|TODO|
| 工業|nuclear_reactor_casing |原子炉筐体 |原子炉マルチブロックの構造材。核反応設備を構成する。 |TODO|-|TODO|
| 工業|nuclear_fuel_assembly |核燃料集合体 |原子炉内部に設置する核燃料用部品。核反応の進行に必要となる。 |TODO|TODO|TODO|
| 工業|nuclear_coolant_port |原子炉冷却ポート |原子炉へ冷却流体を供給・排出する接続部品。 |TODO|TODO|TODO|
| 工業|radiation_monitor |放射線監視装置 |周囲の放射線量を測定し、危険な状態を検知する。 |TODO|TODO|TODO|
| 工業|nuclear_waste_container |核廃棄物保管容器 |核反応で発生した廃棄物を保管する。放射線関連の情報を保持する。 |TODO|TODO|TODO|
| 工業|nuclear_power_generator |原子力発電装置 |原子炉の熱エネルギーを利用して電力を生成する。 |TODO|TODO|TODO|
| 工業|magical_energy_extractor |魔術エネルギー抽出装置 |周囲や専用資源から魔術エネルギーを抽出する。魔術反応工業の基礎設備。 |TODO|TODO|TODO|
| 工業|mako_collector |魔子収集装置 |周囲に存在する魔子を収集する。魔術エネルギーの供給源として使用する。 |TODO|TODO|TODO|
| 工業|magical_reaction_chamber |魔術反応槽 |魔術エネルギーを利用した反応を行い、魔術素材などを製造する。 |TODO|TODO|TODO|
| 工業|magical_energy_storage |魔術エネルギー貯蔵装置 |魔術エネルギーを蓄積・放出する設備。 |TODO|TODO|TODO|
| 工業|magical_energy_connector |魔術エネルギー接続端子 |魔術エネルギーを扱う設備間を接続する。 |TODO|TODO|TODO|
| 工業|magical_materializer |魔術素材生成装置 |魔術エネルギーを利用して特殊な素材を生成する。 |TODO|TODO|TODO|
| 工業|magical_reaction_control_panel |魔術反応制御盤 |魔術反応設備の稼働状態・エネルギー供給・反応条件を管理する。 |TODO|TODO|TODO|
| 工業|star_core_extractor |星核抽出装置 |星核資源を抽出するための高度設備。星核転換工業の基礎となる。 |TODO|TODO|TODO|
| 工業|star_core_reactor |星核反応炉 |星核資源を利用した高密度エネルギー反応を行う。 |TODO|TODO|TODO|
| 工業|high_density_energy_storage |高密度エネルギー貯蔵装置 |高密度エネルギーを蓄積・放出するための設備。通常の電力ストレージとは異なる専用設備。 |TODO|TODO|TODO|
| 工業|matter_transmutation_chamber |物質転換槽 |星核エネルギーを利用して物質の性質や構成を変換する。 |TODO|TODO|TODO|
| 工業|star_core_stabilizer |星核安定化装置 |星核反応の不安定化を抑制し、反応設備を安定稼働させる。 |TODO|TODO|TODO|
| 工業|star_core_energy_converter |星核エネルギー変換装置 |星核由来のエネルギーを別のエネルギー形式へ変換する。 |TODO|TODO|TODO|
| 工業|artemis_engine |アルテミス機関 |アルテミス工業の中核となる機関。独自のエネルギー体系を利用する。 |TODO|TODO|TODO|
| 工業|artemis_core |アルテミスコア |アルテミス機関の中核部品。機関の動作に必要なエネルギー処理を担う。 |TODO|TODO|TODO|
| 工業|artemis_energy_regulator |アルテミスエネルギー制御装置|アルテミス機関のエネルギー出力・供給・安定性を制御する。 |TODO|TODO|TODO|
| 工業|artemis_stabilizer |アルテミス安定化装置 |アルテミス機関の動作を安定化させる。 |TODO|TODO|TODO|
| 工業|artemis_fabricator |アルテミス製造装置 |アルテミス機関を利用し、最上位素材や特殊部品を製造する。 |TODO|TODO|TODO|
| 工業|artemis_energy_storage |アルテミスエネルギー貯蔵装置|アルテミス独自のエネルギーを蓄積・放出する。通常の電力・魔術エネルギー貯蔵装置とは別系統。 |TODO|TODO|TODO|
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
| 戦闘|anti_magic_nullification_ads|対魔術相殺ADS|一定範囲の呪文魔術を無効化し、星座学魔術の威力を大幅に低下させ、神術を効きにくくする|TODO|TODO|TODO|
| 戦闘|facility_local_defense_module|施設局地防衛モジュール|施設を防衛するための基地局|TODO|TODO|TODO|
| 戦闘|anti_line_artillery|対戦線砲|近くに来る戦闘を戦線ごと消し飛ばすための主砲|TODO|TODO|TODO|

## MultiBlock
| 分野 | ID | 日本語名 | 仕様  | 構造Json登録 | 実装 |
|---|---|---|---|---|---|

## Entity
| 分野 | ID | 日本語名 | ステータス | 行動・詳細| 登録状況 | 内部実装 | Assets |
|---|---|---|---|---|---|---|---|
|戦闘|military_drone|軍事ドローン|HP : 300|近くのモンスターもしくは登録されたEntityが一定の範囲内に侵入した際に自動で飛び立ち上から自爆する。任意でコントローラーを接続すると移動や自爆、偵察なども任意でできる。|TODO|TODO|TODO|
|戦闘・魔術|magic_wiven|魔術ワイバーン  |HP : 1000<br/>攻撃力 : 6<br/>MP : 500|プレイヤーを攻撃してくるモンスターの一種。かみつきやテールスイングをしてくるが、火炎呪文と氷結呪文、雷呪文を使用する。|TODO  |TODO  |TODO|