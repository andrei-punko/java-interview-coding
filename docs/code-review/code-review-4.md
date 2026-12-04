# Perform review of this code

How many instances of `PrototypeBean` class will be created?

```java
@Configuration
public class AppConfig {

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public PrototypeBean prototypeBean() {
        return new PrototypeBean();
    }

    @Bean
    public MyService myService() {
        return new MyService();
    }
}

public class MyService {

    @Autowired
    private PrototypeBean prototypeBean;

    public void method() {
        prototypeBean.get();
        prototypeBean.process();
    }
}
```

## Answer

**One instance.** `MyService` is a singleton bean, and `@Autowired` field injection happens once,
while the context creates `MyService`. Both `prototypeBean.get()` and `prototypeBean.process()`
calls use the same `PrototypeBean` instance injected at startup.

More instances would be created if the prototype bean were requested repeatedly from the context, e.g.:

- inject `ObjectProvider<PrototypeBean>` (or `ApplicationContext`) and call `getBean(...)` on every usage;
- make `MyService` itself prototype-scoped;
- use `@Lookup` method injection.
