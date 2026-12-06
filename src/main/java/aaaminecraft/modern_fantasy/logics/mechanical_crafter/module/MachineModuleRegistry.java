package aaaminecraft.modern_fantasy.logics.mechanical_crafter.module;

import java.util.*;

/**
 * 機械モジュールの定義を管理するレジストリ。
 *
 * <p>
 *     モジュールIDをキーとして対応する定数を登録・取得する。
 * </p>
 *
 * <p>
 *     このクラスはMinecraftのレジストリとは独立した、
 *     MOD内部の論理的な定数管理を担当する。
 * </p>
 */
public final class MachineModuleRegistry {

    /** モジュール定義の登録先 */
    private static final Map<String, MachineModuleDefinition> DEFINITIONS =
            new HashMap<>();

    /**
     * 外部からのインスタンス化を禁止する。
     */
    private MachineModuleRegistry() {}

    /**
     * モジュール定義を登録する。
     *
     * @param definition 登録するモジュール定義
     * @throws IllegalArgumentException 定数がnull、またはIDが重複している場合
     */
    public static void register(MachineModuleDefinition definition){
        if (definition == null)
            throw new IllegalArgumentException("Module definition cannot be null.");
        if (DEFINITIONS.containsKey(definition.id()))
            throw new IllegalArgumentException("Module already registered: " + definition.id());

        DEFINITIONS.put(definition.id(), definition);
    }

    /**
     * モジュールIDから定義を取得する。
     *
     * @param id モジュールID
     * @return 定数。未登録の場合はOptional.empty()
     */
    public static Optional<MachineModuleDefinition> get(String id){
        return Optional.ofNullable(DEFINITIONS.get(id));
    }

    /**
     * 登録済みのモジュール定義をすべて取得する。
     *
     * @return 変更不可能な定義一覧
     */
    public static Collection<MachineModuleDefinition> getAll(){
        return Collections.unmodifiableCollection(
                DEFINITIONS.values()
        );
    }

    /**
     * モジュールが登録済みか確認する。
     *
     * @param id モジュールID
     * @return 登録済みならtrue
     */
    public static boolean contains(String id) {
        return DEFINITIONS.containsKey(id);
    }
}
