
        /*
                * 
                *  AllBinary Open License Version 1
                *  Copyright (c) 2011 AllBinary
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
        package org.allbinary.emulator.device




        import java.lang.Object        
        
        
        import kotlin.Array
        import kotlin.reflect.KClass
                    
        
import javax.microedition.khronos.opengles.GL10
import javax.microedition.lcdui.Graphics
import javax.microedition.lcdui.Image
import org.eclipse.swt.SWT
import org.eclipse.swt.graphics.ImageData
import org.eclipse.swt.graphics.ImageLoader
import org.eclipse.swt.graphics.PaletteData
import org.allbinary.AvianUtil
import org.allbinary.data.resource.ResourceUtil
import org.allbinary.graphics.PointFactory
import org.allbinary.graphics.Rectangle
import org.allbinary.graphics.color.BasicColor
import org.allbinary.graphics.color.BasicColorFactory
import org.allbinary.graphics.displayable.CanvasStrings
import org.allbinary.graphics.opengles.OpenGLCapabilities
import org.allbinary.image.PreResourceImageUtil
import org.allbinary.image.opengles.OpenGLESImage
import org.allbinary.logic.communication.log.PreLogUtil
import org.allbinary.string.CommonSeps
import org.allbinary.string.CommonStrings
//TTF
open public class TrueTypeFontUtil : TrueTypeFontUtilBase {
        
companion object {
            
    private val instance: TrueTypeFontUtil = TrueTypeFontUtil()

    open fun getInstance()
        //nullable =  from not(true or (false and true)) = 
: TrueTypeFontUtil{

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return TrueTypeFontUtil.instance
}


        }
            
    private val preResourceImageUtil: PreResourceImageUtil = PreResourceImageUtil.getInstance()!!

    private val widthFloatArray: FloatArray

    var fontImage: OpenGLESImage = OpenGLESImage.NULL_OPENGL_IMAGE

    private val widthScale: Float
private constructor ()                        

                            : super(2){


                            //For kotlin this is before the body of the constructor.
                    

    
                        if(AvianUtil.isAvian())
                        
                                    {
                                    this.widthFloatArray= FloatArray()

                                    }
                                
                        else {
                            this.widthFloatArray= FloatArray()

                        }
                            
this.widthScale= if((this.scale == 2)) {
                            
                            1.2f
                        
                            } else {
                            1f
                            }
    
}


    open fun getFontBitmapGL(gl: GL10, filename: String, cellSize: Int, basicColor: BasicColor)
        //nullable = true from not(false or (false and false)) = true
: Image{
    //var gl = gl
    //var filename = filename
    //var cellSize = cellSize
    //var basicColor = basicColor

        try {
            
    
                        if(this.fontImage == OpenGLESImage.NULL_OPENGL_IMAGE)
                        
                                    {
                                    
    var canvasStrings: CanvasStrings = CanvasStrings.getInstance()!!


    var openGLCapabilities: OpenGLCapabilities = OpenGLCapabilities.getInstance()!!


    
                        if(openGLCapabilities!!.isTextureSizeValid(1024) && this.scale == 2)
                        
                                    {
                                    
    var FONT_ATLAS_1024: String = "/font_1024.png"


    var image: Image = Image.createImageFromInputStream(ResourceUtil.getInstance()!!.getResourceAsStream(FONT_ATLAS_1024))!!

image.setName(canvasStrings!!.FONT_ATLAS)
this.fontImage= this.preResourceImageUtil!!.encapsulate(image) as OpenGLESImage

                                    }
                                
                             else 
    
                        if(openGLCapabilities!!.isTextureSizeValid(512))
                        
                                    {
                                    
    var FONT_ATLAS_512: String = "/font_512.png"


    var image: Image = Image.createImageFromInputStream(ResourceUtil.getInstance()!!.getResourceAsStream(FONT_ATLAS_512))!!

image.setName(canvasStrings!!.FONT_ATLAS)
this.fontImage= this.preResourceImageUtil!!.encapsulate(image) as OpenGLESImage

                                    }
                                
                        else {
                            
    var FONT_ATLAS_512: String = "/font_512.png"


    var image: Image = Image.createImageFromInputStream(ResourceUtil.getInstance()!!.getResourceAsStream(FONT_ATLAS_512))!!

image.setName(canvasStrings!!.FONT_ATLAS)
this.fontImage= this.preResourceImageUtil!!.encapsulate(image) as OpenGLESImage

                        }
                            

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.fontImage

                                    }
                                
                        else {
                            
                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.fontImage

                        }
                            
} catch(e: Exception)
            {

    var commonStrings: CommonStrings = CommonStrings.getInstance()!!

PreLogUtil.putOE(commonStrings!!.EXCEPTION, this, commonStrings!!.EXCEPTION, e)



                            throw RuntimeException()
}

}


    open fun saveFontAtlasAsFile()
        //nullable = true from not(false or (false and true)) = true
{

    var image: Image = this.getFontBitmap(
                            null, cellSize, BasicColorFactory.getInstance()!!.WHITE)!!


    var imageLoader: ImageLoader = ImageLoader()


    var width: Int = image.getWidth()


    var height: Int = image.getHeight()


    var pixels: IntArray = IntArray(width *height)

image.getRGB(pixels, 0, width, 0, 0, width, height)

    var imageData: ImageData = ImageData(width, height, 32, PaletteData(0xFF0000, 0xFF00, 0xFF))





                        for (index in 0 until pixels.size)

        {
pixels[index]= 0xFFFFFF
}





                        for (row in 0 until height)

        {
imageData!!.setPixels(0, row, width, pixels, row *width)
}

imageData!!.transparentPixel= imageData!!.getPixel(0, 0)
imageLoader!!.data= arrayOf(imageData)
imageLoader!!.save(CommonSeps.getInstance()!!.PERIOD +CanvasStrings.getInstance()!!.FONT_ATLAS, SWT.IMAGE_PNG)
}


    open fun getFontBitmap(filename: String, cellSize: Int, basicColor: BasicColor)
        //nullable = true from not(false or (false and false)) = true
: Image{
    //var filename = filename
    //var cellSize = cellSize
    //var basicColor = basicColor

    var cellsPerRow2: Int = this.CELLS_PER_ROW *2


    var cellsPerRow3: Int = this.CELLS_PER_ROW *3


    var cellsPerRow4: Int = this.CELLS_PER_ROW *4


    var cellsPerRow5: Int = this.CELLS_PER_ROW *5


    var cellsPerRow6: Int = this.CELLS_PER_ROW *6


    var cellsPerRow7: Int = this.CELLS_PER_ROW *7


    var image: Image = Image.createImage(textureSize, textureSize)!!


    var graphics: Graphics = image.getGraphics()!!

graphics.setColor(basicColor!!.toInt())

    var biggestHeight: Int = 0


    var bounds: Rectangle = Rectangle(PointFactory.getInstance()!!.createXY(0, 0), cellSize, cellSize)


    var x: Int= 0


    var y: Int= 0





                        for (index in 0 until size)

        {
this.characterArray[0]= pattern[index]
_characterWidth[index]= bounds.getMaxX()

    
                        if(bounds.getMaxY() -bounds.getPoint()!!.getX() > biggestHeight)
                        biggestHeight= bounds.getMaxY() -bounds.getPoint()!!.getX()
x= (index % this.CELLS_PER_ROW) *cellSize
x += (cellSize shr 1)
x -= (_characterWidth[index] shr 1)
y=  -(cellSize shr 1)

    
                        if(index >= this.CELLS_PER_ROW)
                        y += cellSize

    
                        if(index >= cellsPerRow2)
                        y += cellSize

    
                        if(index >= cellsPerRow3)
                        y += cellSize

    
                        if(index >= cellsPerRow4)
                        y += cellSize

    
                        if(index >= cellsPerRow5)
                        y += cellSize

    
                        if(index >= cellsPerRow6)
                        y += cellSize

    
                        if(index >= cellsPerRow7)
                        y += cellSize
y += cellSize
y -= (cellSize shr 2)
graphics.drawChar(this.characterArray[0]!!, x, y, 0)
}


                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image
}


    open fun getFontWidths(filename: String, fontSize: Int)
        //nullable = true from not(false or (false and false)) = true
: IntArray{
var filename = filename
var fontSize = fontSize

    var commonStrings: CommonStrings = CommonStrings.getInstance()!!





                        for (index in 0 until size)

        {
this.characterArray[0]= pattern[index]

    
                        if(this.characterArray[0] == ' ')
                        
                                    {
                                    _characterWidth[index]= (fontSize /4)

                                    }
                                
                        else {
                            
    var shortPatternIndex: Int = this.shortPattern!!.indexOf(this.characterArray[0]!!)


    var w: Int = (this.widthFloatArray[shortPatternIndex] /75).toInt() +19

_characterWidth[index]= w.toInt()

    
                        if(this.characterArray[0] == '.' || this.characterArray[0] == '1')
                        _characterWidth[index] += 4

    
                        if(this.characterArray[0] >= 'a' && this.characterArray[0] < 'k')
                        _characterWidth[index] -= 2

    
                        if(this.characterArray[0] >= 'k' && this.characterArray[0] < 'v')
                        _characterWidth[index] -= 4

    
                        if(this.characterArray[0] >= 'v' && this.characterArray[0] < 'z')
                        _characterWidth[index] -= 8

    
                        if(this.characterArray[0] == 'D')
                        _characterWidth[index] -= 4

    
                        if(this.characterArray[0] >= 'A' && this.characterArray[0] <= 'Z')
                        _characterWidth[index] -= 2

                        }
                            
_characterWidth[index]= (_characterWidth[index] *this.widthScale).toInt()
}


                        //if statement needs to be on the same line and ternary does not work the same way.
                        return _characterWidth
}


}
                
            

