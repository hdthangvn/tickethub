package com.tickethub.tickethub;

import java.util.TimeZone;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TickethubApplicationTests {

	// @SpringBootTest không chạy main(), nên phải đặt múi giờ lại ở đây
	static {
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
	}

	@Test
	void contextLoads() {
	}

}
