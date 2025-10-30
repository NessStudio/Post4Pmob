package com.nemesis.laprakpmob4

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.nemesis.laprakpmob4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var dbKtp: DatabaseKtp
    private lateinit var ktpDao: KtpDao
    private lateinit var appExecutors: AppExecutor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        appExecutors = AppExecutor()
        dbKtp = DatabaseKtp.getDatabase(applicationContext)
        ktpDao = dbKtp.KtpDao()


        val statusOptions = arrayOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.isistatus.adapter = adapter

        updateDataList()

        binding.btnSave.setOnClickListener {
            val nama = binding.isinama.text.toString()
            val nik = binding.isinik.text.toString().toLongOrNull() ?: 0L
            val kab = binding.isikab.text.toString()
            val kec = binding.isikec.text.toString()
            val desa = binding.isidesa.text.toString()
            val rt = binding.isirt.text.toString().toIntOrNull() ?: 0
            val rw = binding.isirw.text.toString().toIntOrNull() ?: 0
            val selectedGenderId = binding.isigender.checkedRadioButtonId
            val gender = if (selectedGenderId == binding.rdb1.id) "Laki-laki" else "Perempuan"
            val status = binding.isistatus.selectedItem.toString()


            if (nama.isEmpty() || nik.toString().isEmpty() || kab.isEmpty() || kec.isEmpty() || desa.isEmpty() || rt.toString().isEmpty() || rw.toString().isEmpty() || selectedGenderId == -1 || status.isEmpty()) {
                Toast.makeText(this@MainActivity, "Semua Data Harus Diisi!!!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }else{
                val newKtp = DataKtp(nama = nama, nik = nik, kabupaten = kab, kecamatan = kec, desa = desa, rt = rt, rw = rw, gender = gender, status = status)
                appExecutors.diskIO.execute{
                    ktpDao.insert(newKtp)
                    runOnUiThread {
                        clearForm()
                    }
                }

                Toast.makeText(this@MainActivity, "Data Berhasil Disimpan", Toast.LENGTH_SHORT).show()

            }

        }

        binding.btnReset.setOnClickListener {
            appExecutors.diskIO.execute {
                ktpDao.deleteAll()
                runOnUiThread {
                    clearForm()
                }
            }
            Toast.makeText(this@MainActivity, "Semua Data Berhasil Dihapus!!!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearForm() {
        binding.isinama.text.clear()
        binding.isinik.text.clear()
        binding.isikab.text.clear()
        binding.isikec.text.clear()
        binding.isidesa.text.clear()
        binding.isirt.text.clear()
        binding.isirw.text.clear()
        binding.isigender.clearCheck()
        binding.isistatus.setSelection(0)
    }

    private fun updateDataList() {
        ktpDao.getAllKtp().observe(this, Observer { ktpList ->
            if (ktpList.isEmpty()) {
                binding.dataList.text = "Belum ada data warga yang tersimpan"
            } else {
                val formattedData = StringBuilder()
                ktpList.forEachIndexed { index, dataKtp ->
                    formattedData.append("${index + 1}. ${dataKtp.nama} (${dataKtp.gender}) - ${dataKtp.status}\n")
                    formattedData.append("NIK : ${dataKtp.nik}\n")
                    formattedData.append("Alamat : RT ${dataKtp.rt}/RW ${dataKtp.rw}, ${dataKtp.desa}, ${dataKtp.kecamatan}, ${dataKtp.kabupaten}\n\n")
                }
                binding.dataList.text = formattedData.toString()
            }
        })
    }
}
