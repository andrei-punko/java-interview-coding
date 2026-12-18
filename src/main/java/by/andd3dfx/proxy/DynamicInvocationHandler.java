package by.andd3dfx.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class DynamicInvocationHandler implements InvocationHandler {

    private SomeInterface1 addOperation = new SomeInterface1Impl();
    private SomeInterface2 multiplyOperation = new SomeInterface2Impl();

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) {
        System.out.println("Invoked method: " + method.getName());

        switch (method.getName()) {
            case "toString":
                return "DynamicProxy";

            case "hashCode":
                return System.identityHashCode(proxy);

            case "equals":
                return proxy == args[0];

            case "performActionOne":
                return addOperation.performActionOne((Integer) args[0]);

            case "performActionTwo":
                return multiplyOperation.performActionTwo((Integer) args[0]);

            default:
                return 42;
        }
    }
}
