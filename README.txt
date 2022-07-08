https://www.yuque.com/docs/share/78cebdcd-782c-4560-81d8-bf1787ff8afd?# 《工具类使用》密码：cg2c

输入框Dailog
AlertEditUtil.Builder(activity as MainActivity)
    .setTitle("标题")
    .setContent("内容内容内容")
    .setHint("hint")
    .setCenter("右侧")
    .setLeftClickListener {alert,str->
        LogUtil.e("左侧")
    }
    .setRightClickListener {alert,str->
        LogUtil.e("右侧")
    }
    .build()
    .show()


获取抽屉编号
deviceCode?.substring(deviceCode.length - 3, deviceCode.length - 2)?.toInt()


Loading提示
LoadingUtil.create(LoadingType.LOADING, activity).show()

ToastUtil提示
ToastUtil.create(ToastType.FALSE, "请选择日期", this)

val blobFeature: ByteArray = Base64.decode(it.fingerToken, Base64.NO_WRAP)
Base64.encodeToString(byte, 0, mergeNum, Base64.NO_WRAP)


时间选择器 it[0]小时  it[1]分钟
TimeHourAlertUtil.create(this) {
    LogUtil.e("1111", it[0])
    LogUtil.e("2222", it[1])
}.setTime("19", "30").show()



登录
showFragment(MainFragment{
    showFragment(HomeFragment())
})



多选弹窗
var alert = AlertCheckUtil.Builder(this).setCheckedPosition(1).addItem("全部").addItem("未处置").addItem("已处置").build(system)
alert.show()

录入人脸 xxx为user表的id data为facetoken data2为照片
var intent = Intent(this, FaceRegisterActivity::class.java)
intent.putExtra(DATA, "xxx")
requestDataLauncher.launch(intent)

private val requestDataLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
    if (result.resultCode == FINGER_CODE) {
        val data = result.data?.getStringExtra(DATA)
        val data2 = result.data?.getStringExtra(DATA2)
    }
}



录入指纹 xxx为user表的id  data为finger_token
var intent = Intent(activity, FingerRegisterActivity::class.java)
intent.putExtra(DATA, "xxx")
requestDataLauncher.launch(intent)

private val requestDataLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
    if (result.resultCode == FINGER_CODE) {
        val data = result.data?.getStringExtra(DATA)

    }
}



数据库操作
TestDatabase.instance.getTestDao().getTest().observe(MainActivity@ this) {
    toastLong(it)
}


btn.clickSingle {
    pool{
        var test = Test(1, null, T2("12312", "城市"))
        var dao = TestDatabase.instance.getTestDao()
        dao.insertAll(test)
    }
}

提示框
AlertUtil.Builder(this)
        .setTitle("标题")
        .setContent("内容内容内容")
        .setLeft("左侧")
        .setRight("右侧")
        .setCenter("右侧")
        .setLeftClickListener {
            LogUtil.e("左侧")
        }
        .setRightClickListener {
            LogUtil.e("右侧")
        }
        .setCenterClickListener {
            it.dismiss()
        }
        .build()
        .show()




关联查询

一对一查询
查询Test表，是否有Test的name与 Test3表的name相同的值 保存到TALL列表中
class TAll(
        @Embedded val t1: Test,
        @Relation(
                parentColumn = "name",
                entityColumn = "name"
        )
        val test3: Test3
)

@Transaction
@Query("SELECT * FROM test")
fun getCpm():LiveData<List<TAll>>


一对多查询
一个Test的name对应多个Test3的name
class TAll(
        @Embedded val t1: Test,
        @Relation(
                parentColumn = "name",
                entityColumn = "name"
        )
        val test3: List<Test3>
)

@Transaction
@Query("SELECT * FROM test")
fun getCpm():LiveData<List<TAll>>





二级列表

class TestAdapter : BaseSecondListAdapter<ChildBean>() {
    override fun setLayout(): Int {
        return R.layout.item1
    }

    override fun setSecondLayout(): Int {
        return R.layout.item2
    }

    override fun onBind(holder: ViewHolder, position: Int, viewType: Int) {
        when (viewType) {
            FIRST -> {
                var bean = showList[position] as TestBean<ChildBean>
                holder.setText(R.id.name, bean.name)
                holder.setText(R.id.age, bean.age.toString())
            }

            SECOND -> {
                var bean = showList[position] as ChildBean
                holder.setText(R.id.address, bean.address)
                holder.setText(R.id.city, bean.city)

            }
        }
    }
}


var adapter = TestAdapter()
recyclerview.adapter = adapter
adapter.setData(list.toMutableList())



数据库

pool{
    var test = Test(1, "123", T2("1街道", "城市"))
    var dao = TestDatabase.instance.getTestDao()
    dao.insertAll(test)
}

频繁任务
FrequentTaskManager.bind(it.hashCode(), object : OnBind<TestBean> {
    override fun bind(t: TestBean) {
        Log.e("0000", t.string)
    }
})

长时任务
EnduringTaskManager.startTask(FUNCTIONLOCK, 500, 1000) {
    LogUtil.e("1111")
}