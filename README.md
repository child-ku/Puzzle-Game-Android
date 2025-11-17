# 安卓拼图小游戏

## 文件说明
* sketchedInterface.png为草图
* record为30s的演示录制视频
* screenshots为两张屏幕截图

## 项目配置
* 安卓版本为3.4

## 功能说明
* 已在相应函数内实现切割图片、随机排列小方块、“New Game”按钮可以重新排序并开始、完成后的相应提示。
* 计时、计步、算分函数基本已实现。
* 可以修改难度为 n x n (n > 3)，已实现。
* 出错处理：输入限制为数字且必须大于等于3，否则会有提示。
* 函数内有必要的注释。
* 新增游戏提示功能：每次游戏最多3次提示，点击Hint按钮可以高亮显示可移动的方块
* 新增用户选择拼图图案功能：可以通过Spinner选择不同的拼图图案（Kitty或Duck）

## 编译运行
1. 确保已安装Android SDK
2. 修改PuzzleGame/local.properties文件，将sdk.dir配置为正确的Android SDK路径
3. 使用Android Studio打开项目并编译运行
