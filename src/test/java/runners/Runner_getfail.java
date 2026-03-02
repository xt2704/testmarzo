package runners;

import com.intuit.karate.junit5.Karate;

public class Runner_getfail {

    @Karate.Test
    Karate testOnlyGet() {
        return Karate.run("classpath:features")
                .tags("@getError")
                .relativeTo(getClass());
    }
}
