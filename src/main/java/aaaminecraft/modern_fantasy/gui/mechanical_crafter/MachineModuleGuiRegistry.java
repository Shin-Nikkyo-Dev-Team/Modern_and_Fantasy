package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import java.util.*;

/**
 * 機械モジュールGUI定義のレジストリ。
 *
 * <p>
 *     モジュールIDをキーとしてGUI定義を登録・取得する。
 * </p>
 */
public final class MachineModuleGuiRegistry {

    /**
     * GUI定義の登録先
     */
    private static final Map<String, MachineModuleGuiDefinition> DEFINITION =
            new HashMap<>();

    /**
     * 外部からのインスタンス化を禁止する
     */
    private MachineModuleGuiRegistry() {}

    /**
     * GUI定義を登録する。
     *
     * @param definition 登録するGUI定義
     */
    public static void register(MachineModuleGuiDefinition definition){
        if (definition == null)
            throw new IllegalArgumentException("GUI definition must not be null.");

        String moduleID = definition.getModuleId();

        if (moduleID == null || moduleID.isBlank())
            throw new IllegalArgumentException("Module ID must not ben null or Blank.");
        if (DEFINITION.containsKey(moduleID))
            throw new IllegalArgumentException("GUI definition already registered: " + moduleID);

        DEFINITION.put(moduleID, definition);
    }

    /**
     * モジュールIDからGUI定義を取得する。
     *
     * @param id モジュールID
     * @return GUI定義
     */
    public static Optional<MachineModuleGuiDefinition> get(String id){
        return Optional.ofNullable(DEFINITION.get(id));
    }

    /**
     * 登録済みGUI定義をすべて取得する。
     *
     * @return 変更不可能なGUI定義一覧
     */
    public static Collection<MachineModuleGuiDefinition> getAll() {
        return Collections.unmodifiableCollection(DEFINITION.values());
    }

    /**
     * GUI定義から登録済みか確認する。
     *
     * @param id モジュールID
     * @return 登録済みならtrue
     */
    public static boolean contains(String id){
        return DEFINITION.containsKey(id);
    }
}
