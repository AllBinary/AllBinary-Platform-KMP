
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
        package org.allbinary.media.image




        import java.lang.Object        
        
        
        import kotlin.Array
        import kotlin.reflect.KClass
                    
        
import javax.microedition.lcdui.Image
import org.allbinary.game.configuration.feature.Features
import org.allbinary.game.configuration.feature.GameFeatureFactory
import org.allbinary.graphics.displayable.DisplayInfoSingleton
import org.allbinary.graphics.opengles.OpenGLFeatureFactory
import org.allbinary.graphics.opengles.OpenGLUtil
import org.allbinary.image.opengles.OpenGLESDeviceImageTranslate
import org.allbinary.image.opengles.OpenGLESImage
import org.allbinary.image.opengles.OpenGLESImageExclusionUtil
import org.allbinary.image.opengles.OpenGLESImageProperties
import org.allbinary.logic.communication.log.LogUtil
import org.allbinary.string.CommonStrings
import org.eclipse.swt.graphics.ImageData
import org.microemu.app.ui.swt.SwtDeviceComponent
import org.microemu.device.swt.PostLoadSwtImmutableImageProcessor
import org.microemu.device.swt.PostLoadSwtMutableImageProcessor
import org.microemu.device.swt.SwtImmutableImage
import org.microemu.device.swt.SwtMutableImage

open public class ImageCopyUtil
            : Object
         {
        
companion object {
            
    private val instance: ImageCopyUtil = ImageCopyUtil()

    open fun getInstance()
        //nullable =  from not(true or (false and true)) = 
: ImageCopyUtil{

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return ImageCopyUtil.instance
}


        }
            
    val logUtil: LogUtil = LogUtil.getInstance()!!
private constructor ()
            : super()
        {
}


    private val commonStrings: CommonStrings = CommonStrings.getInstance()!!

    private val gameFeatureFactory: GameFeatureFactory = GameFeatureFactory.getInstance()!!

    private val features: Features = Features.getInstance()!!

    private val openGLFeatureFactory: OpenGLFeatureFactory = OpenGLFeatureFactory.getInstance()!!

    private val openGLUtil: OpenGLUtil = OpenGLUtil.getInstance()!!

    private val openGLESImageExclusionUtil: OpenGLESImageExclusionUtil = OpenGLESImageExclusionUtil.getInstance()!!

    private val NO_COPY: String = "SWT should not copy images after initial loading as the alpha is not honored"

    private val UNABLE: String = "Unable to scale image without dimensions"

                @Throws(Exception::class)
            
    open fun createImageForRotation(originalImage: Image)
        //nullable = true from not(false or (false and false)) = true
: Image{
    //var originalImage = originalImage

    
                        if(this.features.isFeature(this.openGLFeatureFactory!!.OPENGL))
                        
                                    {
                                    
    var image: Image = originalImage

image= SwtOpenGLESImageBridge.addImage(this.openGLUtil, image)!!

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image

                                    }
                                
                        else {
                            
                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.createImage(originalImage)

                        }
                            
}


                @Throws(Exception::class)
            
    open fun createImage(originalImage: Image)
        //nullable = true from not(false or (false and false)) = true
: Image?{
    //var originalImage = originalImage

    
                        if(!this.features.isFeature(this.gameFeatureFactory!!.POST_IMAGE_LOADING_MODIFICATION))
                        
                                    {
                                    this.logUtil!!.putF(this.NO_COPY, this, this.commonStrings!!.CONSTRUCTOR)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return originalImage

                                    }
                                

    var originalImage2: Image = originalImage


    
                        if(this.features.isFeature(this.openGLFeatureFactory!!.OPENGL))
                        
                                    {
                                    
    
                        if(originalImage!!.getType() >= OpenGLESImage.TYPE)
                        
                                    {
                                    
    var openGLESImage: OpenGLESImage = SwtOpenGLESImageBridge.getOpenGLESImage(originalImage)!!

originalImage2= SwtOpenGLESImageBridge.getBitmapImage(openGLESImage)!!

                                    }
                                

                                    }
                                

    var image: Image? = 
                null
            


    
                        if(originalImage2!!.isMutable())
                        
                                    {
                                    
    var originalMutableImage: SwtMutableImage = originalImage2 as SwtMutableImage

image= SwtMutableImage(SwtDeviceComponent.createImage(originalMutableImage!!.image.getImageData()))

                                    }
                                
                        else {
                            
    var originalImmutableImage: SwtImmutableImage = originalImage2 as SwtImmutableImage

image= SwtMutableImage(SwtDeviceComponent.createImage(originalImmutableImage!!.image.getImageData()))

                        }
                            
image= SwtOpenGLESImageBridge.addImage(this.openGLUtil, image)!!

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image
}


                @Throws(Exception::class)
            
    open fun createImageWH(originalImage: Image, width: Int, height: Int, mutable: Boolean)
        //nullable = true from not(false or (false and false)) = true
: Image?{
    //var originalImage = originalImage
    //var width = width
    //var height = height
    //var mutable = mutable

    var originalImage2: Image = originalImage


    
                        if(!this.features.isFeature(this.gameFeatureFactory!!.POST_IMAGE_LOADING_MODIFICATION))
                        
                                    {
                                    this.logUtil!!.putF(this.NO_COPY, this, this.commonStrings!!.CONSTRUCTOR)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return originalImage

                                    }
                                

    
                        if(this.features.isFeature(this.openGLFeatureFactory!!.OPENGL))
                        
                                    {
                                    
    
                        if(SwtOpenGLESImageBridge.isCustomScaling(this.openGLESImageExclusionUtil, originalImage))
                        
                                    {
                                    
                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.createImage2(originalImage, width, height, mutable)

                                    }
                                

    
                        if(originalImage!!.getType() >= OpenGLESImage.TYPE)
                        
                                    {
                                    
    var openGLESImage: OpenGLESImage = SwtOpenGLESImageBridge.getOpenGLESImage(originalImage)!!

originalImage2= SwtOpenGLESImageBridge.getBitmapImage(openGLESImage)!!

                                    }
                                

                                    }
                                

    var image: Image? = 
                null
            


    
                        if(originalImage2!!.isMutable() && mutable)
                        
                                    {
                                    
    var originalMutableImage: SwtMutableImage = originalImage2 as SwtMutableImage


    
                        if(originalMutableImage!!.getImage() != 
                                    null
                                )
                        
                                    {
                                    
    var imageData2: ImageData = originalMutableImage!!.image.getImageData()!!


    var imageData: ImageData = imageData2!!.scaledTo(width, height)!!

image= SwtMutableImage(SwtDeviceComponent.createImage(imageData))

                                    }
                                
                        else {
                            image= SwtMutableImage(originalMutableImage!!.getName(), PostLoadSwtMutableImageProcessor(originalMutableImage))

                        }
                            

                                    }
                                
                        else {
                            
    var originalImmutableImage: SwtImmutableImage = originalImage2 as SwtImmutableImage


    
                        if(originalImmutableImage!!.getImage() != 
                                    null
                                )
                        
                                    {
                                    
    var imageData2: ImageData = originalImmutableImage!!.image.getImageData()!!


    
                        if(width > 0 && height > 0)
                        
                                    {
                                    
    var imageData: ImageData = imageData2!!.scaledTo(width, height)!!

image= SwtImmutableImage(originalImage!!.getName(), SwtDeviceComponent.createImage(imageData))

                                    }
                                
                        else {
                            this.logUtil!!.putF(UNABLE, this, this.commonStrings!!.CONSTRUCTOR)
image= SwtImmutableImage(originalImmutableImage!!.getName(), PostLoadSwtImmutableImageProcessor(originalImmutableImage))

                        }
                            

                                    }
                                
                        else {
                            image= SwtImmutableImage(originalImmutableImage!!.getName(), PostLoadSwtImmutableImageProcessor(originalImmutableImage))

                        }
                            

                        }
                            
image= SwtOpenGLESImageBridge.addImage(this.openGLUtil, image)!!

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image
}


    private val INFORMATION: String = "about_"

    private val LEADERBOARD: String = "leaderboard"

                @Throws(Exception::class)
            
    open fun createImage2(originalImage: Image, width: Int, height: Int, mutable: Boolean)
        //nullable = true from not(false or (false and false)) = true
: Image?{
    //var originalImage = originalImage
    //var width = width
    //var height = height
    //var mutable = mutable

    var originalImage2: Image = originalImage


    
                        if(!this.features.isFeature(this.gameFeatureFactory!!.POST_IMAGE_LOADING_MODIFICATION))
                        
                                    {
                                    this.logUtil!!.putF(this.NO_COPY, this, this.commonStrings!!.CONSTRUCTOR)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return originalImage

                                    }
                                

    var image: Image? = 
                null
            


    
                        if(this.features.isFeature(this.openGLFeatureFactory!!.OPENGL))
                        
                                    {
                                    
    var displayInfoSingleton: DisplayInfoSingleton = DisplayInfoSingleton.getInstance()!!


    
                        if(originalImage!!.getType() >= OpenGLESImage.TYPE)
                        
                                    {
                                    
    var openGLESImage: OpenGLESImage = SwtOpenGLESImageBridge.getOpenGLESImage(originalImage)!!


    var openGLESImageProperties: OpenGLESImageProperties = openGLESImage!!.openGLESImageProperties


    var openGLWidth: Int = openGLESImage!!.openGLBitmap!!.getWidth()


    var openGLHeight: Int = openGLESImage!!.openGLBitmap!!.getHeight()

openGLESImageProperties!!.scaleX2= ((width.toFloat()) /openGLWidth)
openGLESImageProperties!!.scaleX= openGLESImageProperties!!.scaleX2
openGLESImageProperties!!.scaleY2= ((height.toFloat()) /openGLHeight)
openGLESImageProperties!!.scaleY= openGLESImageProperties!!.scaleY2
openGLESImageProperties!!.scaleX= openGLESImageProperties!!.scaleX *0.75f
openGLESImageProperties!!.scaleY= openGLESImageProperties!!.scaleY *0.75f

    
                        if(originalImage!!.getHeight() % 2 != 0)
                        
                                    {
                                    openGLESImageProperties!!.scaleX2 += 1.0f /openGLWidth
openGLESImageProperties!!.scaleY2 += 1.0f /openGLHeight

                                    }
                                
image= SwtOpenGLESImageBridge.asImage(openGLESImage)!!

                                    }
                                
                        else {
                            image= originalImage

    var openGLESImage: OpenGLESImage = SwtOpenGLESImageBridge.getOpenGLESImage(SwtOpenGLESImageBridge.addImage(this.openGLUtil, image))!!


    var openGLESImageProperties: OpenGLESImageProperties = openGLESImage!!.openGLESImageProperties

openGLESImageProperties!!.scaleX2= ((width.toFloat()) /openGLESImage!!.getWidth()).toFloat()
openGLESImageProperties!!.scaleX= openGLESImageProperties!!.scaleX2
openGLESImageProperties!!.scaleY2= ((height.toFloat()) /openGLESImage!!.getHeight()).toFloat()
openGLESImageProperties!!.scaleY= openGLESImageProperties!!.scaleY2

    
                        if(image.getName()!!.startsWith(this.INFORMATION))
                        
                                    {
                                    openGLESImage!!.openGLESImageTranslate= OpenGLESDeviceImageTranslate()

    var openGLESDeviceImageTranslate: OpenGLESDeviceImageTranslate = openGLESImage!!.openGLESImageTranslate as OpenGLESDeviceImageTranslate

openGLESDeviceImageTranslate!!.translateX= displayInfoSingleton!!.getLastWidth() /1.4f /openGLESImageProperties!!.scaleX
openGLESDeviceImageTranslate!!.translateY= displayInfoSingleton!!.getLastHeight() /4 /openGLESImageProperties!!.scaleY
openGLESImageProperties!!.scaleX= openGLESImageProperties!!.scaleX *0.25f
openGLESImageProperties!!.scaleY= openGLESImageProperties!!.scaleY *0.25f

                                    }
                                
                        else {
                            openGLESImageProperties!!.scaleX= openGLESImageProperties!!.scaleX *0.75f
openGLESImageProperties!!.scaleY= openGLESImageProperties!!.scaleY *0.75f

    
                        if(image.getName()!!.startsWith(this.LEADERBOARD))
                        
                                    {
                                    openGLESImage!!.openGLESImageTranslate= OpenGLESDeviceImageTranslate()

    var openGLESDeviceImageTranslate: OpenGLESDeviceImageTranslate = openGLESImage!!.openGLESImageTranslate as OpenGLESDeviceImageTranslate

openGLESDeviceImageTranslate!!.translateX=  -displayInfoSingleton!!.getLastWidth() /40 /openGLESImageProperties!!.scaleX

                                    }
                                

    
                        if(image.getName()!!.startsWith(this.LEADERBOARD))
                        
                                    {
                                    
                                    }
                                
                        else {
                            openGLESImageProperties!!.scaleX= 1.0f
openGLESImageProperties!!.scaleY= 1.0f

                        }
                            

                        }
                            
image= SwtOpenGLESImageBridge.asImage(openGLESImage)!!

                        }
                            

                                    }
                                
                        else {
                            
    
                        if(originalImage2!!.isMutable() && mutable)
                        
                                    {
                                    
    var originalMutableImage: SwtMutableImage = originalImage2 as SwtMutableImage


    
                        if(originalMutableImage!!.getImage() != 
                                    null
                                )
                        
                                    {
                                    
    var imageData2: ImageData = originalMutableImage!!.image.getImageData()!!


    var imageData: ImageData = imageData2!!.scaledTo(width, height)!!

image= SwtMutableImage(SwtDeviceComponent.createImage(imageData))

                                    }
                                
                        else {
                            image= SwtMutableImage(originalMutableImage!!.getName(), PostLoadSwtMutableImageProcessor(originalMutableImage))

                        }
                            

                                    }
                                
                        else {
                            
    var originalImmutableImage: SwtImmutableImage = originalImage2 as SwtImmutableImage


    
                        if(originalImmutableImage!!.getImage() != 
                                    null
                                )
                        
                                    {
                                    
    var imageData2: ImageData = originalImmutableImage!!.image.getImageData()!!


    var imageData: ImageData = imageData2!!.scaledTo(width, height)!!

image= SwtImmutableImage(originalImage!!.getName(), SwtDeviceComponent.createImage(imageData))

                                    }
                                
                        else {
                            image= SwtImmutableImage(originalImmutableImage!!.getName(), PostLoadSwtImmutableImageProcessor(originalImmutableImage))

                        }
                            

                        }
                            
image= SwtOpenGLESImageBridge.addImage(this.openGLUtil, image)!!

                        }
                            

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image
}


                @Throws(Exception::class)
            
    open fun createImageScale(originalImage: Image, canvasScale: Float, resize: Boolean)
        //nullable = true from not(false or (false and false)) = true
: Image{
    //var originalImage = originalImage
    //var canvasScale = canvasScale
    //var resize = resize

    
                        if(!this.features.isFeature(this.gameFeatureFactory!!.POST_IMAGE_LOADING_MODIFICATION))
                        
                                    {
                                    this.logUtil!!.putF(this.NO_COPY, this, this.commonStrings!!.CONSTRUCTOR)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return originalImage

                                    }
                                

    var newWidth: Int = (originalImage!!.getWidth() *canvasScale).toInt()


    var newHeight: Int = (originalImage!!.getHeight() *canvasScale).toInt()


    
                        if(resize)
                        
                                    {
                                    
    
                        if(newWidth < newHeight)
                        
                                    {
                                    newWidth= newHeight

                                    }
                                

    
                        if(newHeight < newWidth)
                        
                                    {
                                    newHeight= newWidth

                                    }
                                

                                    }
                                

    var image: Image = this.createImageWH(originalImage, newWidth, newHeight, true)!!


    
                        if(image.isMutable())
                        
                                    {
                                    
    var originalImageData: ImageData = (originalImage!!.getImage() as Image).getImageData()!!


    var mutableImage2: SwtMutableImage = image as SwtMutableImage


    var halfWidthDelta: Int = (newWidth -originalImage!!.getWidth()) /2


    var halfHeightDelta: Int = (newHeight -originalImage!!.getHeight()) /2


    var originalPixelArray: IntArray = IntArray(originalImage!!.getWidth() *originalImage!!.getHeight())


    var newPixelArray: IntArray = IntArray(image.getWidth() *image.getHeight())


    var width: Int = originalImage!!.getWidth()


    var height: Int = originalImage!!.getHeight()





                        for (i in 0 until height)

        {
originalImageData!!.getPixels(0, i, width, originalPixelArray, (i *width))
}





                        for (index in halfWidthDelta until width)

        {




                        for (index2 in halfHeightDelta until height)

        {
newPixelArray[index +(index2 *width)]= originalPixelArray[(index -halfWidthDelta) +((index2 -halfHeightDelta) *width)]!!
}

}

(mutableImage2!!.getImage() as org.eclipse.swt.graphics.Image).getImageData()!!.setPixels(0, 0, image.getWidth(), newPixelArray, 0)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image

                                    }
                                
                        else {
                            
    var originalImmutableImage: SwtImmutableImage = image as SwtImmutableImage


    var originalImageData: ImageData = (originalImage!!.getImage() as Image).getImageData()!!


    var halfWidthDelta: Int = (newWidth -originalImage!!.getWidth()) /2


    var halfHeightDelta: Int = (newHeight -originalImage!!.getHeight()) /2


    var originalPixelArray: IntArray = IntArray(originalImage!!.getWidth() *originalImage!!.getHeight())


    var newPixelArray: IntArray = IntArray(image.getWidth() *image.getHeight())


    var width: Int = originalImage!!.getWidth()


    var height: Int = originalImage!!.getHeight()





                        for (i in 0 until height)

        {
originalImageData!!.getPixels(0, i, width, originalPixelArray, (i *width))
}





                        for (index in halfWidthDelta until width)

        {




                        for (index2 in halfHeightDelta until height)

        {
newPixelArray[index +(index2 *width)]= originalPixelArray[(index -halfWidthDelta) +((index2 -halfHeightDelta) *width)]!!
}

}

(originalImmutableImage!!.getImage() as org.eclipse.swt.graphics.Image).getImageData()!!.setPixels(0, 0, image.getWidth(), newPixelArray, 0)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image

                        }
                            
}


}
                
            

