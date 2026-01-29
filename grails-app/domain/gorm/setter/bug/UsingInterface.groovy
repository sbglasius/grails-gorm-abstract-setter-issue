package gorm.setter.bug

class UsingInterface implements InterfaceSetter {

    String foo
    String bar
    
    static constraints = {
        foo nullable: false
        bar nullable: false
    }
}
