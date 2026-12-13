
        /* Generated Code Do Not Modify */
        package org.allbinary.media.image




        import java.lang.Object        
        
        
        import kotlin.Array
        import kotlin.reflect.KClass
                    
        
import javax.microedition.lcdui.Image
import org.allbinary.graphics.opengles.OpenGLUtil
import org.allbinary.image.opengles.OpenGLESImage
import org.allbinary.image.opengles.OpenGLESImageExclusionUtil
// Shares image operations between the SWT and OpenGL implementations. 
open public class SwtOpenGLESImageBridge
            : Object
         {
        
companion object {
            
    open fun addImage(util: OpenGLUtil, image: Image)
        //nullable = true from not(false or (false and false)) = true
: Image{
    //var util = util
    //var image = image

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return util.addImage(image)
}


    open fun isCustomScaling(util: OpenGLESImageExclusionUtil, image: Image)
        //nullable = true from not(false or (false and false)) = true
: Boolean{
    //var util = util
    //var image = image

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return util.isCustomScaling(image)
}


    open fun getOpenGLESImage(image: Image)
        //nullable = true from not(false or (false and false)) = true
: OpenGLESImage{
    //var image = image

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image as OpenGLESImage
}


    open fun getBitmapImage(image: OpenGLESImage)
        //nullable = true from not(false or (false and false)) = true
: Image{
    //var image = image

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image.openGLBitmap!!.getImage()
}


    open fun asImage(image: OpenGLESImage)
        //nullable = true from not(false or (false and false)) = true
: Image{
    //var image = image

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return image
}


        }
            private constructor ()
            : super()
        {
}


}
                
            

