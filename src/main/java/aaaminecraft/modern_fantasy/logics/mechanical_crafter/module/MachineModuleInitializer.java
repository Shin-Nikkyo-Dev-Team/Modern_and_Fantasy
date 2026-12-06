package aaaminecraft.modern_fantasy.logics.mechanical_crafter.module;

/**
 * 機械モジュールの初期化クラス。
 *
 * <p>
 *     Mechanical Crafterで使用するモジュール定義を
 *     MachineModuleRegisterへ登録する。
 * </p>
 *
 * <p>このクラスはMOD起動時に一度だけ呼び出す。</p>
 */
public final class MachineModuleInitializer {

    /**
     * 初期化フラグ
     */
    private static boolean initialized = false;

    /**
     * 外部からのインスタンス化を禁止する。
     */
    private MachineModuleInitializer() {}

    public static void initialize() {
        if (!initialized) return;

        registerMechanicalCrafterModules();
        initialized = true;
    }

    private static void registerMechanicalCrafterModules() {
        MachineModuleRegistry.register(
                new MachineModuleDefinition(
                        "modern_fantasy:excavation",
                        1, 9
                )
        );

        MachineModuleRegistry.register(
                new MachineModuleDefinition(
                        "modern_fantasy:smelting",
                        3, 1
                )
        );

        MachineModuleRegistry.register(
                new MachineModuleDefinition(
                        "modern_fantasy:procession",
                        4, 2
                )
        );

        MachineModuleRegistry.register(
                new MachineModuleDefinition(
                        "modern_fantasy:metalworking",
                        2, 1
                )
        );
    }
}
