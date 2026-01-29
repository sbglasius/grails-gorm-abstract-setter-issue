package gorm.setter.bug

import grails.gorm.transactions.Rollback
import grails.testing.mixin.integration.Integration
import spock.lang.Specification

@Integration
@Rollback
class UsingInterfaceIntegrationSpec extends Specification {

    void "test dirty"() {
        given:
        UsingInterface subject = new UsingInterface(foo: 'foo', bar: 'bar').save(failOnError: true)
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
