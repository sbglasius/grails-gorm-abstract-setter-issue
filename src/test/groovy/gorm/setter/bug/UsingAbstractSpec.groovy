package gorm.setter.bug

import grails.testing.gorm.DataTest
import spock.lang.Specification

class UsingAbstractSpec extends Specification implements DataTest {

    void setup() {
        mockDomain(UsingAbstract)
    }
    
    void "test dirty"() {
        given:
        UsingAbstract subject = new UsingAbstract(foo: 'foo', bar: 'bar').save(failOnError: true)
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
