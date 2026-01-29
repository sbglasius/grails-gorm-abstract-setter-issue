package gorm.setter.bug

class UsingInterfaceViaAbstract extends InterfaceViaAbstractSetter {

    String foo
    String bar
    
    static constraints = {
        foo nullable: false
        bar nullable: false
    }
}
