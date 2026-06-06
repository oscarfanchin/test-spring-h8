# Test profiles

By default, the project runs the test case against the latest stable versions:

```bash
mvn test
```

This uses:

- Spring Framework 7.0.x
- Hibernate ORM 7.x
- Jakarta Persistence 3.2

To run the dedicated snapshot/WIP test case:

```bash
mvn test -Ph8-jpa4
```

This profile uses:

- Spring Framework 7.1.0-SNAPSHOT
- Hibernate ORM 8.0.0-SNAPSHOT
- Jakarta Persistence 4.0.0-M4

The snapshot test is dedicated to reproducing the issue and prints the full stack trace of the failure.
ava.lang.IllegalArgumentException: methods with same signature setProperties(java.lang.Object) but incompatible return types: [interface org.hibernate.query.MutationOrSelectionQuery, interface org.hibernate.query.sql.spi.NativeQueryImplementor]
        at java.base/java.lang.reflect.ProxyGenerator.checkReturnTypes(ProxyGenerator.java:332)
        at java.base/java.lang.reflect.ProxyGenerator.generateClassFile(ProxyGenerator.java:467)
        at java.base/java.lang.reflect.ProxyGenerator.generateProxyClass(ProxyGenerator.java:211)
        at java.base/java.lang.reflect.Proxy$ProxyBuilder.defineProxyClass(Proxy.java:469)
        at java.base/java.lang.reflect.Proxy$ProxyBuilder.build(Proxy.java:578)
        at java.base/java.lang.reflect.Proxy.lambda$getProxyConstructor$1(Proxy.java:398)
