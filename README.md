# Industrial Optimizer

Minecraft Java Edition 1.20.1 / Minecraft Forge 47.4.0向けの、工業系Mod環境を対象にした独立最適化Modです。Create、Applied Energistics 2（AE2）、Mekanismは任意の併用対象であり、本Modの必須依存ではありません。

> **開発初期版です。** 現在実装している最適化は、クライアント側のパーティクル抑制のみです。Create／AE2／Mekanism専用の描画フック、CPU・メモリ・チャンク読込最適化はまだ実装・検証していません。ベンチマーク結果も未取得です。

## 現在の機能

- クライアント設定 `rendering.suppressParticles`（初期値 `false`）を有効にすると、バニラ・Mod製を区別せず、クライアントのパーティクルエンジンへ追加される粒子を全て抑制します。パーティクル生成の一時オブジェクトは生成後に判定されますが、抑制したものはエンジン内に保持・tick・描画されません。
- これは視覚効果だけを変えます。機械の処理、速度、アイテム・液体・ガス・エネルギーの移動、Block Entityのtick、サーバー状態には介入しません。一部の視覚的な手掛かりも見えなくなるため、初期状態では無効です。
- クライアント専用Modとして宣言しており、専用サーバーには導入不要です。描画Mixinはクライアント側だけで使われます。Create、AE2、Mekanismが無くても本Modはロードできます。

設定はゲーム内の「Mods」から本Modの設定画面を開くか、`config/industryoptimizer-client.toml`を編集します。

## ビルド

JDK 17を使用してください。

```bash
./gradlew build
```

出力Jarは `build/libs/industryoptimizer-0.1.0.jar` です。配布前には、対象Mod構成での起動、専用サーバー起動、描画ON/OFF、機械稼働、チャンク再読込を実機で確認してください。このリポジトリのCIはコンパイルとJar生成を確認しますが、性能改善の数値やModパック全体の互換性を保証するものではありません。

## 性能と安全性の検証計画

最適化を追加する場合は、対象環境・ワールド・描画設定を揃え、変更前後のFPS、MSPT/TPS、GC、ヒープ使用量、チャンク読込時間を測定します。機械処理やサーバー側状態へ触れる変更は行わず、機能差・クラッシュ・同期ずれが見つかった最適化は無効化または取り下げます。

## ライセンスと関係性

本ModのソースコードはMIT Licenseです。Create、AE2、Mekanismとは独立した非公式プロジェクトであり、各プロジェクトのソースコード、アセット、名称・ロゴを同梱しません。各Modとの互換性や推奨バージョンを公認するものではありません。

---

# Industrial Optimizer (English)

An independent optimization mod for industrial-heavy modpacks on Minecraft Java Edition 1.20.1 and Minecraft Forge 47.4.0. Create, Applied Energistics 2 (AE2), and Mekanism are optional companion mods, not required dependencies.

> **Early development.** The only optimization currently implemented is client-side particle suppression. Dedicated rendering hooks for Create/AE2/Mekanism, CPU/memory optimizations, chunk-loading changes, and benchmark results are not implemented or verified yet.

## Current feature

- The client config `rendering.suppressParticles` (default `false`) suppresses every particle added to the client particle engine, vanilla or modded; there is no category allowlist. The short-lived particle object may already have been created, but suppressed particles are not retained, ticked, or rendered by the engine.
- This affects visuals only. It does not modify machine processing, speed, item/fluid/gas/energy transfer, block-entity ticks, or server state. Damage, block-break, potion, and modded visual cues can disappear, so the option is off by default.
- This is declared as a client-only mod and is not required on dedicated servers. Its rendering mixin is client-side only. The mod has no hard dependency on Create, AE2, or Mekanism.

Open this mod's config from the in-game Mods screen or edit `config/industryoptimizer-client.toml`.

## Build

Use JDK 17.

```bash
./gradlew build
```

The output JAR is `build/libs/industryoptimizer-0.1.0.jar`. Before distribution, test startup with the intended mod set, dedicated-server startup, the option both on and off, machine operation, and chunk reloads. CI checks compilation and JAR production; it does not claim measured performance gains or certify an entire modpack.

## Performance and safety validation plan

For each future optimization, compare FPS, MSPT/TPS, GC activity, heap usage, and chunk-load time under the same world and settings. Do not alter server simulation or machine state. Disable or remove any optimization that causes gameplay differences, crashes, or synchronization issues.

## License and relationship

This mod's source code is licensed under the MIT License. It is an independent, unofficial project and does not bundle source code, assets, names, or logos from Create, AE2, or Mekanism. Compatibility or endorsement by those projects is not implied.
