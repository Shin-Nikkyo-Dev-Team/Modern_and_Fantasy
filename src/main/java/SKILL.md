---
name: java
description: Javaの書き方がわからない時に利用する。
---
# Javaのラムダ系列についての書き方と理解
---
## 1. まずラムダ式とは何か
普通のメソッドは、クラスの中に定義して呼び出す。

```java
public static int calculate() {
    return 10 + 20;
}
```
呼び出すときは、

```java
int result = calculate();
```

となる。\
一方、ラムダ式は処理そのものを値として扱える。
```java
() -> 10 + 20
```

これだけだと、まだ計算は実行されない。\
これは、 「引数なしで呼び出されたら、10 + 20を実行して結果を返す処理」 を表している。\
つまり、処理を変数に格納できる。\
```java
Supplier<Integer> calculation = () -> 10 + 20;
```

この時点では `calculation` に30が入っているわけではない。 **30を返す処理が入っている。**
実行するには、
```java
int result = calculation.get();
```

とする。

## 2.処理の流れ

`() -> 10 + 20` -> 処理を定義する \
`Supplier<Integer> calculation` -> 処理を変数に格納する\
`calculation.get()` -> 処理を実行する\
**結果：30**

---
## 3. Supplierとは何か

`Supplier<T>` はJava標準ライブラリの関数型インターフェース。
役割は非常に単純。

**→ 引数を受け取らず、値を1つ返す処理を表現する。**
```java
Supplier<String> supplier = () -> "Hello";
```

この場合、
- 引数：なし
- 戻り値：String
- 実行方法：`get()`

となる。\
通常のメソッドに置き換えると、こういうイメージ。

```java
public static String getText() {
    return "Hello";
}
```

ただし、Supplierはメソッドそのものではなく、`get()` というメソッドを持つオブジェクトだ。
### MFBlocksでの使用例

```java
private static Supplier<BlockBehaviour.Properties> METAL_PROPERTIES =
        () -> BlockBehaviour.Properties.of()
                .strength(3.0F, 6.0F);
```

これを分解すると、
| 部分                          | 意味          |
| --------------------------- | ----------- |
| `Supplier`                  | 値を供給する処理    |
| `BlockBehaviour.Properties` | 供給する値の型     |
| `()`                        | 引数なし        |
| `->`                        | 処理の開始       |
| `Properties.of()`           | 新しいプロパティを生成 |

そして、必要になったときに、
```java
BlockBehaviour.Properties properties = METAL_PROPERTIES.get();
```

とする。\
これで新しいPropertiesが取得できる。\
**Q.なぜSupplierを使うのか？** → **A.毎回同じプロパティ設定を書く必要がなくなるから。さらに、呼び出すたびに新しいPropertiesを生成できるから。**

---
## 3. Functionとは何か

次は `Function<T, R>`。
Supplierとの違いは、引数を受け取ること。 **何かを受け取って、別の値に変換して返す処理。**

```java
Function<Integer, String> converter = number -> "Number: " + number;
```

意味はこう。
| 部分         | 意味      |
| ---------- | ------- |
| `Function` | 変換処理    |
| `Integer`  | 入力の型    |
| `String`   | 出力の型    |
| `number`   | 受け取った引数 |
| `->`       | 処理の開始   |

実行するには、
```java
String result = converter.apply(100);
```

結果は `"Number: 100"`。 \
通常のメソッドにすると、

```java
public static String convert(Integer number) {
    return "Number: " + number;
}
```

に相当する。\
実行メソッドは `apply()` だ。

## 4. SupplierとFunctionの違い

ここは覚えておくと便利。
| インターフェース            | 入力  | 出力      | 実行メソッド     |
| ------------------- | --- | ------- | ---------- |
| `Supplier<T>`       | なし  | T       | `get()`    |
| `Function<T,R>`     | T   | R       | `apply()`  |
| `Consumer<T>`       | T   | なし      | `accept()` |
| `Predicate<T>`      | T   | boolean | `test()`   |
| `BiFunction<T,U,R>` | TとU | R       | `apply()`  |

特にこの4つ。
- Supplier：BlockやBlockEntityを生成する
- Function：入力を別の型に変換する
- Consumer：受け取った値に対して処理する
- Predicate：条件を判定する

### Column. これがMFBlocksでどう使われているのか

現在のMFBlocks.MFBlockEntryは以下となっている。

```java
public MFBlockEntry(
        String name,
        Supplier<BlockBehaviour.Properties> properties,
        Function<BlockBehaviour.Properties, T> factory
) {
    // ...
}
```
これを日本語に翻訳すると、

- `String name`：登録する名前
- `Supplier<Properties>`：Blockの設定を取得する処理
- `Function<Properties, T>`：設定を受け取ってBlockを生成する処理

となる。実際に登録するときは、

```java
new MFBlockEntry<>(
        "thermal_burner",
        () -> BlockBehaviour.Properties.of().strength(3.0F),
        properties -> new ThermalBurnerBlock(properties)
);
```
こう書ける。この2つのラムダ式は別の仕事をしている。

**① Supplier：プロパティを用意する**

```java
() -> BlockBehaviour.Properties.of().strength(3.0F)
```
引数なしでBlockの設定を返す。

**② Function：Blockを生成する**

```java
properties -> new ThermalBurnerBlock(properties)
```

受け取った設定を使ってBlockを作る。\
この仕組みを使うことで、MFBlockEntryはBlockの具体的な種類を知らなくても、渡された生成処理を使ってBlockを作れる。\
これが、登録クラスを汎用化できる理由だ。

# **6. ラムダ式の書き方を整理する**

実は、ラムダ式にはいくつかの書き方がある。

| 書き方                              | 意味       |
| -------------------------------- | -------- |
| `() -> 100`                      | 引数なし     |
| `value -> value * 2`             | 引数1つ     |
| `(a, b) -> a + b`                | 引数2つ     |
| `value -> { return value * 2; }` | 複数行の処理   |
| `() -> new MyBlock()`            | オブジェクト生成 |

また、次の書き方もできる。

```java
ThermalBurnerBlock::new
```
これはメソッド参照と呼ばれる。\
例えば、

```java
properties -> new ThermalBurnerBlock(properties)
```

と、

```java
ThermalBurnerBlock::new
```

は、このケースでは同じように扱える。 \
「ThermalBurnerBlockのコンストラクタを呼び出す処理を渡している」という意味である。