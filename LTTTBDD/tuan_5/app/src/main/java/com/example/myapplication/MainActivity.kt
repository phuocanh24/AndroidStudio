package com.example.myapplication

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var listView: ListView
    lateinit var btnPopup: Button
    lateinit var adapter: ArrayAdapter<String>

    val data = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listView)
        btnPopup = findViewById(R.id.btnPopup)

        // dữ liệu
        data.add("iPhone")
        data.add("Samsung")
        data.add("Oppo")
        data.add("Xiaomi")
        data.add("Nokia")

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_activated_1,
            data
        )

        listView.adapter = adapter

        // bật chọn nhiều item
        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE_MODAL

        listView.setMultiChoiceModeListener(object : AbsListView.MultiChoiceModeListener {

            override fun onItemCheckedStateChanged(
                mode: ActionMode,
                position: Int,
                id: Long,
                checked: Boolean
            ) {
                val count = listView.checkedItemCount
                mode.title = "$count đã chọn"
            }

            override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
                menuInflater.inflate(R.menu.context_menu, menu)
                return true
            }

            override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean {
                return false
            }

            override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {

                when (item.itemId) {

                    R.id.menu_delete -> {

                        val checked = listView.checkedItemPositions

                        for (i in data.size - 1 downTo 0) {
                            if (checked.get(i)) {
                                data.removeAt(i)
                            }
                        }

                        adapter.notifyDataSetChanged()
                    }

                    R.id.menu_share -> {
                        Toast.makeText(applicationContext,"Share",Toast.LENGTH_SHORT).show()
                    }
                }

                mode.finish()
                return true
            }

            override fun onDestroyActionMode(mode: ActionMode) {}

        })

        // Popup Menu
        btnPopup.setOnClickListener {

            val popup = PopupMenu(this, btnPopup)

            popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)

            popup.setOnMenuItemClickListener {

                when(it.itemId){

                    R.id.popup_edit ->
                        Toast.makeText(this,"Edit",Toast.LENGTH_SHORT).show()

                    R.id.popup_delete ->
                        Toast.makeText(this,"Delete",Toast.LENGTH_SHORT).show()
                }

                true
            }

            popup.show()
        }
    }
}