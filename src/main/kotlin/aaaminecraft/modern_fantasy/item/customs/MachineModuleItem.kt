package aaaminecraft.modern_fantasy.item.customs

import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleDefinition
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleRegistry
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import java.util.Collections
import java.util.Optional

/**
 * 機械に装着するモジュールアイテムの基底クラス。
 *
 * 個別モジュールの加工処理は担当せず、モジュールIDと装着可能な機械の情報を保持する。
 *
 * @author Rei
 */
class MachineModuleItem(
    properties: Properties,
    /** モジュール固有の識別子。 */
    val moduleId: ResourceLocation,
    compatibleMachines: Set<ResourceLocation>
) : Item(properties) {

    /** このモジュールを装着可能な機械のID一覧。 */
    val compatibleMachines: Set<ResourceLocation> =
        Collections.unmodifiableSet(compatibleMachines.toMutableSet())

    /** 登録済みのモジュール定義。 */
    val definition: Optional<MachineModuleDefinition>
        get() = MachineModuleRegistry.get(moduleId.toString())

    /** 指定された機械にこのモジュールを装着できるか判定する。 */
    fun isCompatibleWith(machineId: ResourceLocation): Boolean = compatibleMachines.contains(machineId)
}
