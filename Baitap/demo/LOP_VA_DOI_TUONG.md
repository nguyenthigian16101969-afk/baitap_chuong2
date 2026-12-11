# Bai tap Lop va Doi tuong

De de xem, loi giai duoc chia thanh hai thu muc:

- `src/main/java/com/example/lopdoituong/phan1`: Bai 1 den Bai 5.
- `src/main/java/com/example/lopdoituong/phan2`: Bai 6 den Bai 13 va 5 bai ArrayList.

## Cach chay

Mo `src/main/java/com/example/lopdoituong/Main.java` trong VS Code va chon **Run Java**. Menu dau tien cho chon Phan 1 hoac Phan 2; moi phan co menu bai rieng. Chon `0` de quay lai.

Neu chay bang PowerShell, tai thu muc `Baitap/demo`:

```powershell
New-Item -ItemType Directory -Force target\classes | Out-Null
$sourceFiles = Get-ChildItem -Recurse src\main\java\com\example\lopdoituong -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d target\classes $sourceFiles
java -cp target/classes com.example.lopdoituong.Main
```

PDF khong neu moc diem xep loai o Bai 10; chuong trinh dung cac moc: Gioi tu 8.0, Kha tu 6.5, Trung binh tu 5.0, con lai la Yeu.
