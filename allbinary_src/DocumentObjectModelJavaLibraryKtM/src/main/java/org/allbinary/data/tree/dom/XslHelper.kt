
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
        package org.allbinary.data.tree.dom




        import java.lang.Object        
        
        import java.lang.System
        
        import java.lang.Thread
        
        
        import kotlin.Array
        import kotlin.reflect.KClass
                    
        
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.OutputStream
import java.io.StringBufferInputStream
import java.util.Objects
import java.util.concurrent.Callable
import java.util.function.Supplier
import javax.xml.transform.Source
import javax.xml.transform.Templates
import javax.xml.transform.Transformer
import javax.xml.transform.TransformerFactory
import javax.xml.transform.TransformerFactoryConfigurationError
import javax.xml.transform.URIResolver
import javax.xml.transform.stream.StreamResult
import javax.xml.transform.stream.StreamSource
import org.allbinary.data.tree.dom.document.XmlDocumentHelper
import org.w3c.dom.Document
//import org.allbinary.data.tree.dom.document.DomDocumentHelper;
open public class XslHelper
            : Object
         {
        
companion object {
            
open public class Processor
            : Object
         {
        
companion object {
            
    val QUIXSLT_FACTORY_PROPERTY: String = "allbinary.xslt.quixslt.factory"

    val GAE: Processor = named("GAE", "org.apache.xalan.processor.TransformerFactoryImpl")!!

    val JAXP: Processor = Processor("JAXP", 
                            //Otherwise - argument - MethodReferenceExpr
)

    val JDK_XSLTC: Processor = named("JDK_XSLTC", "com.sun.org.apache.xalan.internal.xsltc.trax.TransformerFactoryImpl")!!

    val SAXON: Processor = named("SAXON", "net.sf.saxon.TransformerFactoryImpl")!!

    val XALAN: Processor = named("XALAN", "org.apache.xalan.xsltc.trax.TransformerFactoryImpl")!!

    val QUIXSLT: Processor = Processor("QUIXSLT", 
                            //Otherwise - argument - MethodReferenceExpr
)

    open fun named(name: String, factoryClass: String)
        //nullable = true from not(false or (false and false)) = true
: Processor{
    //var name = name
    //var factoryClass = factoryClass

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return Processor(name, 
                            //Otherwise - argument - LambdaExpr
)
}


    open fun loadFactory(factoryClass: String)
        //nullable = true from not(false or (false and false)) = true
: TransformerFactory{
    //var factoryClass = factoryClass

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return TransformerFactory.newInstance(factoryClass, Thread.currentThread()!!.getContextClassLoader())
}


    open fun newQuiXsltFactory()
        //nullable = true from not(false or (false and true)) = true
: TransformerFactory{

    var factoryClass: String = System.getProperty(QUIXSLT_FACTORY_PROPERTY, "")!!.trim()!!


    
                        if(factoryClass!!.isEmpty())
                        
                                    {
                                    


                            throw TransformerFactoryConfigurationError("QuiXSLT requires a JAXP adapter on the classpath. Set " +QUIXSLT_FACTORY_PROPERTY +" to its TransformerFactory class name.")

                                    }
                                

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return loadFactory(factoryClass)
}


        }
            
    private val name: String

    private val factory: Supplier<TransformerFactory>
private constructor (name: String, factory: Supplier<TransformerFactory>)
            : super()
        {
    //var name = name
    //var factory = factory
this.name= name
this.factory= factory
}


    open fun newTransformerFactory()
        //nullable = true from not(false or (false and true)) = true
: TransformerFactory{

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.factory.get()
}


    override fun toString()
        //nullable =  from not(false or (true and true)) = 
: String{

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.name
}


}
                
            // Caches a single stylesheet and recompiles it when the selected processor changes. 
open public class TemplatesCache
            : Object
         {
        
/*Static stuff is not allowed for Kotlin inner classescompanion object {
            *//*
        }
            */


    private val resolver: URIResolver

    private var processor: Processor

    private var templates: Templates
public constructor (resolver: URIResolver)
            : super()
        {
    //var resolver = resolver
this.resolver= resolver
}


                @Throws(Exception::class)
            @Synchronized //TWB - This is not allowed for Kotlin native. Instead use Coroutine logic instead.

    open fun get(stylesheet: Callable<*>)
        //nullable = true from not(false or (false and false)) = true
: Templates{
    //var stylesheet = stylesheet

    var selected: Processor = XslHelper.getInstance()!!.getProcessor()!!


    
                        if(this.templates == 
                                    null
                                 || this.processor != selected)
                        
                                    {
                                    
    var factory: TransformerFactory = selected.newTransformerFactory()!!

factory.setURIResolver(this.resolver)
this.templates= factory.newTemplates(stylesheet.call())!!
this.processor= selected

                                    }
                                

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.templates
}


}
                
            
    private val instance: XslHelper = XslHelper()

    open fun getInstance()
        //nullable =  from not(true or (false and true)) = 
: XslHelper{

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return XslHelper.instance
}


        }
            
    private var processor: Processor = Processor.JAXP

    open fun getProcessor()
        //nullable = true from not(false or (false and true)) = true
: Processor{

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.processor
}


    open fun setProcessor(processor: Processor)
        //nullable = true from not(false or (false and false)) = true
{
    //var processor = processor
this.processor= Objects.requireNonNull(processor)!!
}


    open fun newTransformerFactory()
        //nullable = true from not(false or (false and true)) = true
: TransformerFactory{

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.processor.newTransformerFactory()
}

private constructor ()
            : super()
        {
}


                @Throws(Exception::class)
            
    open fun translate(xsltStreamSource: StreamSource, xmlStreamSource: StreamSource, streamResult: StreamResult)
        //nullable = true from not(false or (false and false)) = true
: OutputStream{
    //var xsltStreamSource = xsltStreamSource
    //var xmlStreamSource = xmlStreamSource
    //var streamResult = streamResult

        try {
            
    var transformerFactory: TransformerFactory = this.newTransformerFactory()!!


    var transformer: Transformer = transformerFactory!!.newTransformer(xsltStreamSource)!!

transformer.transform(xmlStreamSource, streamResult)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return streamResult!!.getOutputStream()
} catch(e: Exception)
            {



                            throw e
}

}


                @Throws(Exception::class)
            
    open fun translate(resolver: URIResolver, xsltStreamSource: StreamSource, xmlStreamSource: StreamSource, streamResult: StreamResult)
        //nullable = true from not(false or (false and false)) = true
: OutputStream{
    //var resolver = resolver
    //var xsltStreamSource = xsltStreamSource
    //var xmlStreamSource = xmlStreamSource
    //var streamResult = streamResult

        try {
            
    var tFactory: TransformerFactory = this.newTransformerFactory()!!

tFactory!!.setURIResolver(resolver)

    var transformer: Transformer = tFactory!!.newTransformer(xsltStreamSource)!!

transformer.transform(xmlStreamSource, streamResult)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return streamResult!!.getOutputStream()
} catch(e: Exception)
            {



                            throw e
}

}


                @Throws(Exception::class)
            
    open fun translateTemplate(templates: Templates, xmlStreamSource: StreamSource)
        //nullable = true from not(false or (false and false)) = true
: String{
    //var templates = templates
    //var xmlStreamSource = xmlStreamSource

        try {
            
    var outputStream: ByteArrayOutputStream = ByteArrayOutputStream()


    var streamResult: StreamResult = StreamResult(outputStream)

templates.newTransformer()!!.transform(xmlStreamSource, streamResult)

                        //if statement needs to be on the same line and ternary does not work the same way.
                        return streamResult!!.getOutputStream()!!.toString()
} catch(e: Exception)
            {



                            throw e
}

}


                @Throws(Exception::class)
            
    open fun translate(xsltStreamSource: StreamSource, xmlDocument: Document)
        //nullable = true from not(false or (false and false)) = true
: String{
    //var xsltStreamSource = xsltStreamSource
    //var xmlDocument = xmlDocument

        try {
            
    var outputStream: ByteArrayOutputStream = ByteArrayOutputStream()


                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.translate(xsltStreamSource, StreamSource(StringBufferInputStream(XmlDocumentHelper.toString(xmlDocument))), StreamResult(outputStream))!!.toString()
} catch(e: Exception)
            {



                            throw e
}

}


                @Throws(Exception::class)
            
    open fun translate(xsltStreamSource: StreamSource, xmlStreamSource: StreamSource)
        //nullable = true from not(false or (false and false)) = true
: String{
    //var xsltStreamSource = xsltStreamSource
    //var xmlStreamSource = xmlStreamSource

        try {
            
    var outputStream: ByteArrayOutputStream = ByteArrayOutputStream()


                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.translate(xsltStreamSource, xmlStreamSource, StreamResult(outputStream))!!.toString()
} catch(e: Exception)
            {



                            throw e
}

}


                @Throws(Exception::class)
            
    open fun translate(resolver: URIResolver, xsltStreamSource: StreamSource, xmlStreamSource: StreamSource)
        //nullable = true from not(false or (false and false)) = true
: String{
    //var resolver = resolver
    //var xsltStreamSource = xsltStreamSource
    //var xmlStreamSource = xmlStreamSource

        try {
            
    var outputStream: ByteArrayOutputStream = ByteArrayOutputStream()


                        //if statement needs to be on the same line and ternary does not work the same way.
                        return this.translate(resolver, xsltStreamSource, xmlStreamSource, StreamResult(outputStream))!!.toString()
} catch(e: Exception)
            {



                            throw e
}

}


                @Throws(Exception::class)
            
    open fun export(outputFile: File, xsltFilePath: String, xmlDocument: Document)
        //nullable = true from not(false or (false and false)) = true
{
    //var outputFile = outputFile
    //var xsltFilePath = xsltFilePath
    //var xmlDocument = xmlDocument

        try {
            outputFile!!.createNewFile()
this.translate(StreamSource(xsltFilePath), StreamSource(StringBufferInputStream(XmlDocumentHelper.toString(xmlDocument))), StreamResult(outputFile))
} catch(e: Exception)
            {



                            throw e
}

}


}
                
            

