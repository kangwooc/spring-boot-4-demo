# 스프링 부트 4 변경점

스프링 부트 4에서는 여러 가지 중요한 변경점이 도입되었습니다. 주요 변경점은 다음과 같습니다:

- 자바 25 지원: 스프링 부트 4는 자바 25를 공식적으로 지원하며, 최신 자바 기능을 활용할 수 있습니다
- 코틀린 2 지원: 코틀린 2.2가 스프링 부트 4에서 기본 지원됩니다.
  - 하지만, 25/11/22일 기준, JDK 25를 적용하려고 했으나 실패함.
  - The JVM level was changed from '25' to '24' as the Kotlin version does not support Java 25 yet.
- 의존성 업데이트: 스프링 부트 4는 다양한 라이브러리와 프레임워크의 최신 버전을 포함하고 있습니다.
  - 예: 스프링 스타터 라이브러리가 용도에 따라 세분화됨
  ```kotlin
    implementation("org.springframework.boot:spring-boot-starter-web") // spring boot 3.x
    implementation("org.springframework.boot:spring-boot-starter-webmvc") // spring boot 4.x
  ```
  - 또한 이전 버전의 경우, RestClient 기능이 Web 라이브러리에 포함되어 있었으나, 스프링 부트 4에서는 별도의 스타터로 분리됨
  ```kotlin
    implementation("org.springframework.boot:spring-boot-restclient:4.0.0") // spring boot 4.x
  ```
- Jackson 3 지원: 스프링 부트 4는 Jackson 3을 기본적으로 사용하여 JSON 처리 성능과 기능이 향상되었습니다.
  - Jackson 3.0은 단순한 업데이트가 아닌 메이저 버전 업그레이드입니다. 이는 다음과 같은 의미 있는 개선을 제공합니다:
    - 성능 향상: JSON 파싱과 생성 속도가 대폭 개선되어 대용량 데이터 처리에 유리
    - 메모리 효율성: 메모리 사용량 최적화로 더 안정적인 애플리케이션 운영
    - 최신 Java 기능 지원: Java 17 이상의 Records, Pattern Matching 등 완벽 지원
    - 향상된 보안: 최신 보안 표준과 취약점 대응
  - 라이브러리 path도 변경
    ```kotlin
      implementation("com.fasterxml.jackson:jackson-module-kotlin") // spring boot 3.x
      implementation("tools.jackson.module:jackson-module-kotlin") // spring boot 4.x
    ```
- 빈 등록 방법
  - 스프링 부트 4에서는 BeanRegistrar라는 새로운 방식을 도입하여 빈 등록을 보다 유연하게 처리할 수 있습니다.
    - 사용되면 좋은 부분
      - 빈을 런타임의 조건에 따라 등록할 때
      - 비슷한 타입의 빈을 프로그래밍으로 선택적으로 등록할 때
      - 선택적으로 빈을 등록할때 
      - 복잡한 빈 등록 로직이 필요할 때
  - 예제 코드는 beanregistrar를 보시면 됩니다.

## Reference
- https://www.danvega.dev/blog/programmatic-bean-registration
- 
