package runners;

import com.intuit.karate.junit5.Karate;

public class Runner_delete {

    @Karate.Test
    Karate testOnlyGet() {
        return Karate.run("classpath:features")
                .tags("@delete")
                .relativeTo(getClass());
    }
}
