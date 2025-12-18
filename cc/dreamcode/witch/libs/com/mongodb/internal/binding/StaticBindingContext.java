/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.binding;

import cc.dreamcode.witch.libs.com.mongodb.RequestContext;
import cc.dreamcode.witch.libs.com.mongodb.ServerApi;
import cc.dreamcode.witch.libs.com.mongodb.internal.binding.BindingContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.connection.OperationContext;
import cc.dreamcode.witch.libs.com.mongodb.internal.session.SessionContext;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;

public class StaticBindingContext
implements BindingContext {
    private final SessionContext sessionContext;
    private final ServerApi serverApi;
    private final RequestContext requestContext;
    private final OperationContext operationContext;

    public StaticBindingContext(SessionContext sessionContext, @Nullable ServerApi serverApi, RequestContext requestContext, OperationContext operationContext) {
        this.sessionContext = sessionContext;
        this.serverApi = serverApi;
        this.requestContext = requestContext;
        this.operationContext = operationContext;
    }

    @Override
    public SessionContext getSessionContext() {
        return this.sessionContext;
    }

    @Override
    @Nullable
    public ServerApi getServerApi() {
        return this.serverApi;
    }

    @Override
    public RequestContext getRequestContext() {
        return this.requestContext;
    }

    @Override
    public OperationContext getOperationContext() {
        return this.operationContext;
    }
}

