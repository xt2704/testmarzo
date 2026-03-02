package runners;

import com.intuit.karate.junit5.Karate;

public class Runner_all {

    @Karate.Test
    Karate testAll() {
        return Karate.run("classpath:features")
                .relativeTo(getClass());
    }
}
