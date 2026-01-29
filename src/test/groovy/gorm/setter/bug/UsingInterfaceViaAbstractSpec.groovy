package gorm.setter.bug

import grails.testing.gorm.DataTest
import spock.lang.Specification

class UsingInterfaceViaAbstractSpec extends Specification implements DataTest {

    void setup() {
        mockDomain(UsingInterfaceViaAbstract)
    }
    
    void "test dirty"() {
        given:
        UsingInterfaceViaAbstract subject = new UsingInterfaceViaAbstract(foo: 'foo', bar: 'bar').save(failOnError: true)
        when: 'changing the regular proprty "bar"'
        subject.bar = 'BAR'
        then: 'I expect it to be dirty'
        subject.isDirty('bar')
        when: 'changing the inherited property "foo"'
        subject.foo = 'FOO'
        then: 'I expect it to be dirty'
        subject.isDirty('foo')
    }
}
