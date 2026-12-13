/*
 *
 *  AllBinary Open License Version 1
 *  Copyright (c) 2006 AllBinary
 *
 *  By agreeing to this license you and any business entity you represent are
 *  legally bound to the AllBinary Open License Version 1 legal agreement.
 *
 *  You may obtain the AllBinary Open License Version 1 legal agreement from
 *  AllBinary or the root directory of AllBinary's AllBinary Platform repository.
 *
 *  Created By: Travis Berthelot
 */

/* Generated Code Do Not Modify */
package org.allbinary.game.layer.building

import javax.microedition.lcdui.Font
import javax.microedition.lcdui.Graphics
import org.allbinary.game.ag.layer.hud.basic.NumberStringHud
import org.allbinary.game.ag.layer.hud.basic.NumberStringHudFactory
import org.allbinary.game.graphics.hud.BasicHudFactory
import org.allbinary.game.layer.NullPathFindingLayer
import org.allbinary.game.layer.PathFindingLayerInterface
import org.allbinary.game.layer.SelectionHudPaintable
import org.allbinary.graphics.color.BasicColor
import org.allbinary.graphics.font.MyFontProcessor
import org.allbinary.logic.communication.log.LogUtil
import org.allbinary.logic.math.MathUtil
import org.allbinary.string.CommonStrings

open public class BuildingInfoHudPaintable : SelectionHudPaintable {

    companion object {

        private val instance: BuildingInfoHudPaintable = BuildingInfoHudPaintable()

        open fun getInstance()
        // nullable =  from not(true or (false and true)) =
        : BuildingInfoHudPaintable {

            // if statement needs to be on the same line and ternary does not work the same way.
            return BuildingInfoHudPaintable.instance
        }

        open public class BuildingNumberHud : NumberStringHud {

            /*Static stuff is not allowed for Kotlin inner classescompanion object {
             */
            /*
            }
                */

            private val baseTextX: Int

            private val baseY: Int

            private val row: Int

            private val prefixLength: Int

            private val positionBeforeMeasurement: Boolean

            constructor(
                label: String,
                maximum: Int,
                basicHudFactory: BasicHudFactory,
                basicColor: BasicColor,
                baseTextX: Int,
                baseY: Int,
                row: Int,
                prefixLength: Int,
                positionBeforeMeasurement: Boolean,
            ) : super(
                label,
                maximum,
                basicHudFactory!!.ABSOLUTE,
                basicHudFactory!!.HORIZONTAL,
                0,
                basicColor,
            ) {
                // var label = label
                // var maximum = maximum
                // var basicHudFactory = basicHudFactory
                // var basicColor = basicColor
                // var baseTextX = baseTextX
                // var baseY = baseY
                // var row = row
                // var prefixLength = prefixLength
                // var positionBeforeMeasurement = positionBeforeMeasurement

                // For kotlin this is before the body of the constructor.

                this.baseTextX = baseTextX
                this.baseY = baseY
                this.row = row
                this.prefixLength = prefixLength
                this.positionBeforeMeasurement = positionBeforeMeasurement
            }

            override fun updateMeasurement(graphics: Graphics)
                // nullable = true from not(false or (false and false)) = true
            {
                // var graphics = graphics

                if (!this.positionBeforeMeasurement) {

                    super.updateMeasurement(graphics)
                }

                var font: Font = graphics.getFont()!!

                this.updateMaxWidth = this.baseTextX + this.prefixLength * font.getHeight()
                this.updateMaxHeight = this.baseY + this.row * font.getHeight()

                if (this.positionBeforeMeasurement) {

                    super.updateMeasurement(graphics)
                }
            }
        }
    }

    val logUtil: LogUtil = LogUtil.getInstance()!!

    private val HEALTH: String = "Health:"

    private val productivityHud: NumberStringHud

    private val efficiencyHud: NumberStringHud

    private val healthHud: NumberStringHud

    private val maxHealthHud: NumberStringHud

    private var rtsLayer: PathFindingLayerInterface = NullPathFindingLayer.NULL_PATH_FINDING_LAYER

    private var currentHealth: Int = 0

    private constructor() {

        var numberStringHudFactory: NumberStringHudFactory = NumberStringHudFactory.getInstance()!!

        var productivityHud: NumberStringHud = numberStringHudFactory!!.NULL_NUMBER_STRING_HUD

        var efficiencyHud: NumberStringHud = numberStringHudFactory!!.NULL_NUMBER_STRING_HUD

        var healthHud: NumberStringHud = numberStringHudFactory!!.NULL_NUMBER_STRING_HUD

        var maxHealthHud: NumberStringHud = numberStringHudFactory!!.NULL_NUMBER_STRING_HUD

        try {

            var basicHudFactory: BasicHudFactory = BasicHudFactory.getInstance()!!

            var basicColor: BasicColor = this.getBasicColorP()!!

            var textX: Int = this.textX

            var y: Int = this.y

            productivityHud =
                BuildingNumberHud(
                    "Productivity:",
                    999,
                    basicHudFactory,
                    basicColor,
                    textX,
                    y,
                    1,
                    0,
                    true,
                )
            efficiencyHud =
                BuildingNumberHud(
                    "Efficiency:",
                    999,
                    basicHudFactory,
                    basicColor,
                    textX,
                    y,
                    2,
                    0,
                    false,
                )
            healthHud =
                BuildingNumberHud(
                    this.HEALTH,
                    99999,
                    basicHudFactory,
                    basicColor,
                    textX,
                    y,
                    3,
                    0,
                    true,
                )
            maxHealthHud =
                BuildingNumberHud(
                    "/ ",
                    99999,
                    basicHudFactory,
                    basicColor,
                    textX,
                    y,
                    3,
                    this.HEALTH.length + 1,
                    false,
                )
        } catch (e: Exception) {

            var commonStrings: CommonStrings = CommonStrings.getInstance()!!

            this.logUtil!!.put(commonStrings!!.EXCEPTION, this, commonStrings!!.CONSTRUCTOR, e)
        }

        this.productivityHud = productivityHud
        this.efficiencyHud = efficiencyHud
        this.healthHud = healthHud
        this.maxHealthHud = maxHealthHud
    }

    override fun updateMeasurement(graphics: Graphics)
        // nullable = true from not(false or (false and false)) = true
    {
        // var graphics = graphics

        var font: Font = graphics.getFont()!!

        var totalLength: Int =
            this.HEALTH.length + MathUtil.getInstance()!!.getTotalDigits(this.currentHealth)

        this.maxHealthHud!!.setX(this.textX + MyFontProcessor.defaultStringWidth(font, totalLength))
        this.myFontProcessor = MyFontProcessor.getInstance()
    }

    override fun setBasicColorP(basicColor: BasicColor)
        // nullable = true from not(false or (false and false)) = true
    {
        var basicColor = basicColor
        super.setBasicColorP(basicColor)
        this.productivityHud!!.setBasicColorP(basicColor)
        this.efficiencyHud!!.setBasicColorP(basicColor)
        this.healthHud!!.setBasicColorP(basicColor)
        this.maxHealthHud!!.setBasicColorP(basicColor)
    }

    override fun paint(graphics: Graphics)
        // nullable = true from not(false or (false and false)) = true
    {
        var graphics = graphics
        super.paint(graphics)
        this.myFontProcessor!!.process(graphics)
        this.productivityHud!!.paint(graphics)
        this.efficiencyHud!!.paint(graphics)
        this.healthHud!!.paint(graphics)
        this.maxHealthHud!!.paint(graphics)
        this.getAnimationInterface()!!.paintXY(graphics, this.imageX, this.y)
    }

    override fun updateSelectionInfo()
        // nullable = true from not(false or (false and true)) = true
    {

        var buildingLayer: BuildingLayer = this.rtsLayer as BuildingLayer

        this.setName(buildingLayer!!.getName())
        this.setAnimationInterface(buildingLayer!!.getVerticleBuildAnimationInterface())
        this.productivityHud!!.set(buildingLayer!!.getProductivity())
        this.efficiencyHud!!.set(buildingLayer!!.getEfficiency() / 100)
        this.currentHealth = buildingLayer!!.getHealthInterface()!!.getHealth()
        this.healthHud!!.set(this.currentHealth)
        this.myFontProcessor = this.updateMyFontProcessor
        this.maxHealthHud!!.set(buildingLayer!!.getHealthInterface()!!.getMaxHealth())
    }

    open fun setRtsLayer(rtsLayer: PathFindingLayerInterface)
        // nullable = true from not(false or (false and false)) = true
    {
        var rtsLayer = rtsLayer
        this.rtsLayer = rtsLayer
    }
}
