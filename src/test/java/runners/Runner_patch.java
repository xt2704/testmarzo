package runners;

import com.intuit.karate.junit5.Karate;

public class Runner_patch {

    @Karate.Test
    Karate testOnlyGet() {
        return Karate.run("classpath:features")
                .tags("@patch")
                .relativeTo(getClass());
    }
}
