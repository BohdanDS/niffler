package guru.qa.niffler.jupiter.extension;

import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public interface SuiteExtension extends BeforeAllCallback {

    @Override
    default void beforeAll(ExtensionContext context) throws Exception {
        final ExtensionContext rootContext = context.getRoot();
        rootContext.getStore(ExtensionContext.Namespace.GLOBAL)
                .getOrComputeIfAbsent(
                        this.getClass(),
                        key ->{ //попадает сюда только в самый первый раз, так как при последующем вызове будет возвращать thus.getClass()
                            beforeSuit(rootContext);
                            return new ExtensionContext.Store.CloseableResource(){

                                @Override
                                public void close() throws Throwable {
                                    afterSuit();
                                }
                            };
                        }
                );
    }

    default void beforeSuit(ExtensionContext context) {
    }

    default void afterSuit() {
    }

}
