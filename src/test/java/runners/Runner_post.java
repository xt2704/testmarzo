package runners;

import com.intuit.karate.junit5.Karate;

public class Runner_post {

    @Karate.Test
    Karate testOnlyGet() {
        return Karate.run("classpath:features")
                .tags("@post")
                .relativeTo(getClass());
    }
}
