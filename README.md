# Modern and Fantasy

**A Minecraft Forge 1.20.1 Modification Project**

[日本語](#日本語) | [English](#english)

---

# 日本語

## 概要

**Modern and Fantasy**は、Minecraft Forge 1.20.1を対象とした、大規模な魔法工学・産業・戦闘・探索をテーマとするMODプロジェクトです。

現代的な工業技術とファンタジー世界の魔法体系を融合させ、プレイヤーがさまざまな技術や魔法を研究・開発・利用できる世界を構築することを目指しています。

単なるブロックやアイテムの追加にとどまらず、エネルギー、機械、ネットワーク、魔法、戦闘などの各システムを相互に連携させることを重視しています。

## 基本情報

| 項目 | 内容 |
|---|---|
| Project Name | Modern and Fantasy |
| Mod ID | `modern_fantasy` |
| Minecraft | 1.20.1 |
| Mod Loader | Minecraft Forge |
| Java Version | 17 |
| Main Package | `aaaminecraft.modern_fantasy` |
| Development Languages | Java / Kotlin |
| Build System | Gradle |

## 開発言語

本プロジェクトでは、JavaとKotlinの両方を正式な開発言語として採用しています。

開発者は自身の習熟度や実装内容に応じて、どちらの言語を使用しても構いません。

JavaとKotlinは同一のJVM上で動作し、相互に連携できます。

- Javaを使用した既存システムの保守・拡張
- Kotlinを使用した新規機能の実装
- 両言語から利用できる共通API
- Java向け・Kotlin向けの利用APIの提供

言語によって機能やパッケージを分断せず、システム単位で統一された構造を維持します。

## 主要開発分野

- 魔法工学システム
- 電子エネルギー・魔術エネルギー
- エネルギーネットワーク
- 機械・製造システム
- モジュール式機械
- GUIフレームワーク
- 戦闘システム
- アニメーションシステム
- 探索・各種ゲームプレイ機能

詳細は [`docs/DEVELOPMENT_GOALS.md`](docs/DEVELOPMENT_GOALS.md) を参照してください。

## 開発環境

### 必要環境

- JDK 17
- Minecraft Forge 1.20.1
- Gradle Wrapper
- Java / Kotlin対応IDE
- Git

### ビルド

Windows:

```bat
gradlew.bat build
```

Linux / macOS:

```bash
./gradlew build
```

開発クライアントの起動:

```bash
./gradlew runClient
```

※実際のGradleタスクはプロジェクトの設定に従います。

## ソースコード構成

JavaとKotlinはソースディレクトリを分けますが、パッケージ体系は共通です。

```text
src/main/
├── java/
│   └── aaaminecraft/modern_fantasy/
├── kotlin/
│   └── aaaminecraft/modern_fantasy/
└── resources/
```

同じ機能に関係するJavaとKotlinのクラスは、同じ論理パッケージに配置できます。

## 開発方針

- システム間の連携を重視する。
- 再利用可能な基盤を構築する。
- APIと内部実装の責務を分離する。
- JavaとKotlinの相互運用性を維持する。
- 将来の機能追加を考慮した設計を行う。
- 既存の動作を不用意に破壊しない。

## ドキュメント

| Document | Description |
|---|---|
| `README.md` | プロジェクト概要 |
| `docs/DEVELOPMENT_GOALS.md` | 開発理念・目標・システム構想 |

---

# English

## Overview

**Modern and Fantasy** is a large-scale Minecraft modification project for Minecraft Forge 1.20.1.

The project focuses on combining modern industrial technology with fantasy magic systems, creating an integrated world where players can research, develop, and utilize various technologies and magical systems.

Rather than simply adding blocks and items, the project emphasizes interconnected systems such as energy, machinery, networks, magic, and combat.

## Basic Information

| Item | Description |
|---|---|
| Project Name | Modern and Fantasy |
| Mod ID | `modern_fantasy` |
| Minecraft | 1.20.1 |
| Mod Loader | Minecraft Forge |
| Java Version | 17 |
| Main Package | `aaaminecraft.modern_fantasy` |
| Development Languages | Java / Kotlin |
| Build System | Gradle |

## Development Languages

This project officially supports both Java and Kotlin.

Developers may choose either language according to their experience and implementation preferences.

Both languages run on the JVM and can interoperate with each other.

- Maintenance and extension of existing Java systems
- Implementation of new features using Kotlin
- Shared APIs accessible from both languages
- Language-friendly APIs for Java and Kotlin developers

The project does not separate its systems or package structure by programming language. All features remain part of one unified architecture.

## Main Development Areas

- Magic Engineering Systems
- Electronic and Magical Energy
- Energy Networks
- Machinery and Manufacturing
- Modular Machinery
- GUI Framework
- Combat Systems
- Animation Systems
- Exploration and Gameplay Features

For details, see [`docs/DEVELOPMENT_GOALS.md`](docs/DEVELOPMENT_GOALS.md).

## Development Environment

### Requirements

- JDK 17
- Minecraft Forge 1.20.1
- Gradle Wrapper
- An IDE with Java and Kotlin support
- Git

### Build

Windows:

```bat
gradlew.bat build
```

Linux / macOS:

```bash
./gradlew build
```

Launch the development client:

```bash
./gradlew runClient
```

Actual Gradle tasks depend on the project configuration.

## Source Structure

Java and Kotlin source directories are separate, but their package hierarchy is shared.

```text
src/main/
├── java/
│   └── aaaminecraft/modern_fantasy/
├── kotlin/
│   └── aaaminecraft/modern_fantasy/
└── resources/
```

Java and Kotlin classes belonging to the same feature may reside in the same logical package.

## Development Principles

- Prioritize integration between systems.
- Build reusable foundations.
- Separate API responsibilities from internal implementations.
- Maintain Java and Kotlin interoperability.
- Design with future extensions in mind.
- Avoid unnecessary breakage of existing functionality.

## Documentation

| Document | Description |
|---|---|
| `README.md` | Project overview |
| `docs/DEVELOPMENT_GOALS.md` | Vision, objectives, and system architecture |