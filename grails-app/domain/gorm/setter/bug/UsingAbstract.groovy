package gorm.setter.bug

class UsingAbstract extends AbstractSetter {

    String foo
    String bar
    
    static constraints = {
        foo nullable: false
        bar nullable: false
    }
}
