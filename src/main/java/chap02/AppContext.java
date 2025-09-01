package chap02;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppContext { //Bean을 만드는 공장 설계
	
	@Bean
	public Greeter greeter() { //빈으로 생성시 클래스 이름으로 메소를 만듬
		Greeter g =new Greeter();
		g.setFormat("%s");
		return g;
	}
	
	@Bean
	public Greeter greeter1() { //빈으로 생성시 클래스 이름으로 메소를 만듬
		Greeter g =new Greeter();
		g.setFormat("%s");
		return g;
	}
}
