package kr.runanoise.zombiesaddon.config

import kr.runanoise.zombiesaddon.MODID
import kr.runanoise.zombiesaddon.config.categories.*
import kr.runanoise.zombiesaddon.enums.HudAnchor
import kr.runanoise.zombiesaddon.hudeditor.HudElement
import net.minecraftforge.common.config.Configuration
import net.minecraftforge.fml.client.event.ConfigChangedEvent
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent

object ZAConfig {
    lateinit var config: Configuration

    val hud = HudConfig()

    val general = General()
    val modules = Modules()
    val pv = PlayerVisibility()
    val blockAlarm = BlockAlarm()
    val notLast = NotLast()
    val autoSplits = AutoSplits()
    val internalTimer = InternalTimer()
    val waveDelays = WaveDelays()
    val sla = SpawnLimitAction()
    val autoRejoin = AutoRejoin()
    val lw = LastWeapons()
    val recorder = Recorder()
    val patcher = Patcher()
    val otherMods = OtherMods()


    fun init(config: Configuration) {
        this.config = config
        config.load()
        sync()
    }

    fun sync() {
        general.sync(config)
        modules.sync(config)
        pv.sync(config)
        blockAlarm.sync(config)
        notLast.sync(config)
        autoSplits.sync(config)
        internalTimer.sync(config)
        waveDelays.sync(config)
        sla.sync(config)
        autoRejoin.sync(config)
        lw.sync(config)
        recorder.sync(config)
        patcher.sync(config)
        otherMods.sync(config)

        hud.sync()

//        HudUtils.autoSplitsX = config.get("HUD", "autoSplitsX", -1.0).double
//        HudUtils.autoSplitsY = config.get("HUD", "autoSplitsY", -1.0).double
//        HudUtils.waveDelaysX = config.get("HUD", "waveDelaysX", -1.0).double
//        HudUtils.waveDelaysY = config.get("HUD", "waveDelaysY", -1.0).double
//        HudUtils.powerupPatternsX = config.get("HUD", "powerupPatternsX", -1.0).double
//        HudUtils.powerupPatternsY = config.get("HUD", "powerupPatternsY", -1.0).double
//        HudUtils.modNameX = config.get("HUD", "modNameX", -1.0).double
//        HudUtils.modNameY = config.get("HUD", "modNameY", -1.0).double
//        HudUtils.toggleTextX = config.get("HUD", "toggleTextX", -1.0).double
//        HudUtils.toggleTextY = config.get("HUD", "toggleTextY", -1.0).double
    }

    fun save() {
        config.save()
        sync()
    }

    @SubscribeEvent
    fun onConfigChanged(event: ConfigChangedEvent.OnConfigChangedEvent) {
        if (event.modID == MODID) save()
    }

    fun getElements() = listOf(
        general.getCategoryElement(),
        modules.getCategoryElement(),
        pv.getCategoryElement(),
        blockAlarm.getCategoryElement(),
        notLast.getCategoryElement(),
        autoSplits.getCategoryElement(),
        internalTimer.getCategoryElement(),
        waveDelays.getCategoryElement(),
        sla.getCategoryElement(),
        autoRejoin.getCategoryElement(),
        lw.getCategoryElement(),
        recorder.getCategoryElement(),
        patcher.getCategoryElement(),
        otherMods.getCategoryElement()
    )

    class HudConfig {
        val modName = Pos("Mod Name")
        val toggleText = Pos("Toggle Text")
        val internalTimer = Pos("Internal Timer")
        val waveDelays = Pos("Wave Delays")
        val zsv = Pos("Zombies Strat Viewer")
        val sla = Pos("Spawn Limit Action")
        val pow = Pos("Powerup Patterns")

        fun sync() {
            modName.sync()
            toggleText.sync()
            internalTimer.sync()
            waveDelays.sync()
            zsv.sync()
            sla.sync()
            pow.sync()
        }

        fun save() {
            modName.save()
            toggleText.save()
            internalTimer.save()
            waveDelays.save()
            zsv.save()
            sla.save()
            pow.save()
            config.save()
        }

        data class Pos(private val name: String, var anchor: HudAnchor, var x: Double, var y: Double) {
            constructor(name: String): this(name, HudAnchor.TOP_LEFT, -1.0, -1.0)

            fun sync() {
                anchor = HudAnchor.fromText(config.get("HUD", "$name Anchor", HudAnchor.TOP_LEFT.name).string)
                x = config.get("HUD", "$name X", -1.0).double
                y = config.get("HUD", "$name Y", -1.0).double
            }

            fun save() {
                config.get("HUD", "$name Anchor", HudAnchor.TOP_LEFT.name).set(anchor.name)
                config.get("HUD", "$name X", -1.0).set(x)
                config.get("HUD", "$name Y", -1.0).set(y)
            }

            fun set(hudElement: HudElement) {
                anchor = hudElement.anchor
                x = hudElement.x
                y = hudElement.y
            }
        }
    }
}