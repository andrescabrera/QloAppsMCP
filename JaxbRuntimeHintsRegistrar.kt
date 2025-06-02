@Component
class JaxbRuntimeHints : RuntimeHintsRegistrar {
    
    override fun registerHints(hints: RuntimeHints, classLoader: ClassLoader?) {
        hints.reflection()
            .registerType(JAXBContext::class.java, MemberCategory.INVOKE_PUBLIC_CONSTRUCTORS)
            .registerType(JAXBContext::class.java, MemberCategory.INVOKE_PUBLIC_METHODS)
        
        // Register your JAXB model classes
        // hints.reflection().registerType(YourJaxbClass::class.java, 
        //     MemberCategory.DECLARED_FIELDS, MemberCategory.INVOKE_PUBLIC_CONSTRUCTORS)
    }
}