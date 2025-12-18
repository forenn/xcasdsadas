/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client;

import cc.dreamcode.witch.libs.com.mongodb.ReadConcern;
import cc.dreamcode.witch.libs.com.mongodb.ReadPreference;
import cc.dreamcode.witch.libs.com.mongodb.WriteConcern;
import cc.dreamcode.witch.libs.com.mongodb.annotations.ThreadSafe;
import cc.dreamcode.witch.libs.com.mongodb.client.AggregateIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.ChangeStreamIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.ClientSession;
import cc.dreamcode.witch.libs.com.mongodb.client.ListCollectionNamesIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.ListCollectionsIterable;
import cc.dreamcode.witch.libs.com.mongodb.client.MongoCollection;
import cc.dreamcode.witch.libs.com.mongodb.client.model.CreateCollectionOptions;
import cc.dreamcode.witch.libs.com.mongodb.client.model.CreateViewOptions;
import cc.dreamcode.witch.libs.org.bson.Document;
import cc.dreamcode.witch.libs.org.bson.codecs.configuration.CodecRegistry;
import cc.dreamcode.witch.libs.org.bson.conversions.Bson;
import java.util.List;

@ThreadSafe
public interface MongoDatabase {
    public String getName();

    public CodecRegistry getCodecRegistry();

    public ReadPreference getReadPreference();

    public WriteConcern getWriteConcern();

    public ReadConcern getReadConcern();

    public MongoDatabase withCodecRegistry(CodecRegistry var1);

    public MongoDatabase withReadPreference(ReadPreference var1);

    public MongoDatabase withWriteConcern(WriteConcern var1);

    public MongoDatabase withReadConcern(ReadConcern var1);

    public MongoCollection<Document> getCollection(String var1);

    public <TDocument> MongoCollection<TDocument> getCollection(String var1, Class<TDocument> var2);

    public Document runCommand(Bson var1);

    public Document runCommand(Bson var1, ReadPreference var2);

    public <TResult> TResult runCommand(Bson var1, Class<TResult> var2);

    public <TResult> TResult runCommand(Bson var1, ReadPreference var2, Class<TResult> var3);

    public Document runCommand(ClientSession var1, Bson var2);

    public Document runCommand(ClientSession var1, Bson var2, ReadPreference var3);

    public <TResult> TResult runCommand(ClientSession var1, Bson var2, Class<TResult> var3);

    public <TResult> TResult runCommand(ClientSession var1, Bson var2, ReadPreference var3, Class<TResult> var4);

    public void drop();

    public void drop(ClientSession var1);

    public ListCollectionNamesIterable listCollectionNames();

    public ListCollectionsIterable<Document> listCollections();

    public <TResult> ListCollectionsIterable<TResult> listCollections(Class<TResult> var1);

    public ListCollectionNamesIterable listCollectionNames(ClientSession var1);

    public ListCollectionsIterable<Document> listCollections(ClientSession var1);

    public <TResult> ListCollectionsIterable<TResult> listCollections(ClientSession var1, Class<TResult> var2);

    public void createCollection(String var1);

    public void createCollection(String var1, CreateCollectionOptions var2);

    public void createCollection(ClientSession var1, String var2);

    public void createCollection(ClientSession var1, String var2, CreateCollectionOptions var3);

    public void createView(String var1, String var2, List<? extends Bson> var3);

    public void createView(String var1, String var2, List<? extends Bson> var3, CreateViewOptions var4);

    public void createView(ClientSession var1, String var2, String var3, List<? extends Bson> var4);

    public void createView(ClientSession var1, String var2, String var3, List<? extends Bson> var4, CreateViewOptions var5);

    public ChangeStreamIterable<Document> watch();

    public <TResult> ChangeStreamIterable<TResult> watch(Class<TResult> var1);

    public ChangeStreamIterable<Document> watch(List<? extends Bson> var1);

    public <TResult> ChangeStreamIterable<TResult> watch(List<? extends Bson> var1, Class<TResult> var2);

    public ChangeStreamIterable<Document> watch(ClientSession var1);

    public <TResult> ChangeStreamIterable<TResult> watch(ClientSession var1, Class<TResult> var2);

    public ChangeStreamIterable<Document> watch(ClientSession var1, List<? extends Bson> var2);

    public <TResult> ChangeStreamIterable<TResult> watch(ClientSession var1, List<? extends Bson> var2, Class<TResult> var3);

    public AggregateIterable<Document> aggregate(List<? extends Bson> var1);

    public <TResult> AggregateIterable<TResult> aggregate(List<? extends Bson> var1, Class<TResult> var2);

    public AggregateIterable<Document> aggregate(ClientSession var1, List<? extends Bson> var2);

    public <TResult> AggregateIterable<TResult> aggregate(ClientSession var1, List<? extends Bson> var2, Class<TResult> var3);
}

