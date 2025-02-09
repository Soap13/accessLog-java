<#assign base=ctx.contextPath />
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Demo</title>
    <!-- 请勿在项目正式环境中引用该 layui.css 地址 -->
    <link href="${base}/layui/css/layui.css" rel="stylesheet">
</head>
<style type="text/css">
    html,body {
        height: 100%;
        margin: 0;
        padding: 0;
    }

    .body-height{
        min-height: 60%;
    }

    .layui-nav * {
        font-size: 18px;
        /* 设置导航栏字体大小为18px */
    }

    .layui-form-item .layui-input-inline {
        width: 60%;
    }
</style>
<!-- style="background-color: #16baaa;" -->