package com.example.demo;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.test.ShellAssertions;
import org.springframework.shell.test.ShellTestClient;
import org.springframework.shell.test.ShellTestClient.InteractiveShellSession;
import org.springframework.shell.test.autoconfigure.ShellTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;

import static org.awaitility.Awaitility.await;

import io.cucumber.java.ja.ならば;
import io.cucumber.java.ja.もし;
import io.cucumber.java.ja.前提;
import io.cucumber.spring.CucumberContextConfiguration;

@CucumberContextConfiguration
@ShellTest
@DirtiesContext(classMode = ClassMode.AFTER_CLASS)
public class TestSteps{

  @Autowired
  ShellTestClient client;

  InteractiveShellSession session;

  @前提("todoリストが空である")
  public void todoリストが空である() throws Exception {
    session = client
      .interactive()
      .run();
    await().atMost(2, TimeUnit.SECONDS).untilAsserted(() -> {
      ShellAssertions.assertThat(session.screen())
        .containsText("shell");
    });
    session.write(session.writeSequence().command("remove 0").build());
    await().atMost(2, TimeUnit.SECONDS).untilAsserted(() -> {
      ShellAssertions.assertThat(session.screen())
        .containsText("Invalid index");
    });
    client.close();
  }

  @もし("todoアイテム{string}を追加する")
  public void todoアイテムを追加する(String item) {
    session.write(session.writeSequence().text("add " + item).carriageReturn().build());
    await().atMost(2, TimeUnit.SECONDS).untilAsserted(() -> {
      ShellAssertions.assertThat(session.screen())
        .containsText("Added: " + item);
    });
  }

  @ならば("todoリストに{string}が含まれているべき")
  public void todoリストにが含まれているべき(String item) {
    session.write(session.writeSequence().text("list").carriageReturn().build());
    await().atMost(2, TimeUnit.SECONDS).untilAsserted(() -> {
      ShellAssertions.assertThat(session.screen())
        .containsText(item);
    });
  }

  @もし("インデックス{int}のtodoアイテムを削除する")
  public void インデックスのtodoアイテムを削除する(int index) {
    session.write(session.writeSequence().text("remove " + index).carriageReturn().build());
    await().atMost(2, TimeUnit.SECONDS).untilAsserted(() -> {
      ShellAssertions.assertThat(session.screen())
        .containsText("Removed");
    });
  }

  @ならば("todoリストに{string}が含まれていないべき")
  public void todoリストにが含まれていないべき(String item) {
    session.write(session.writeSequence().text("list").carriageReturn().build());
    await().atMost(2, TimeUnit.SECONDS).untilAsserted(() -> {
      ShellAssertions.assertThat(session.screen())
        .containsText("[]");
    });
  }
}
