# libs/

编译 `Random Foresight` 需要下面三个 jar，因为版权原因 **不要提交到 GitHub**（`.gitignore` 已经忽略 `libs/*.jar`）。
把它们放到本目录下即可，`build.gradle` 会以 `compileOnly` 的方式引用：

| 文件 | 来源 |
| --- | --- |
| `desktop-1.0.jar` | 你的 Slay the Spire 安装目录（Steam → 右键游戏 → 管理 → 浏览本地文件） |
| `ModTheSpire.jar` | <https://github.com/kiooeht/ModTheSpire/releases> |
| `BaseMod.jar` | <https://github.com/daviscook477/BaseMod/releases> |

放好之后在仓库根目录执行：

```bash
gradle build     # 产物：build/libs/RandomForesight-1.0.0.jar
gradle dist      # 额外复制一份 build/libs/RandomForesight.jar
```

> 在 GitHub Actions 上构建时，可以把这三个 jar 打成一个 zip 再做 Base64，
> 存进仓库 Secret `STS_LIBS_BASE64`，工作流会在构建前还原到 `libs/`。
