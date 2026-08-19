:: Spring Boot ::                (v4.1.0)

2026-08-19T16:41:57.710+07:00  INFO 13696 --- [bai2] [  restartedMain] c.res.bai2.Session6B2Application  : Starting Session6B2Application using Java 25.0.3 with PID 13696 (D:\RIKKEI\AI Intergration in Action\Session6_TH\bai2\build\classes\java\main started by Admin in D:\RIKKEI\AI Intergration in Action\Session6_TH\bai2)
2026-08-19T16:41:57.715+07:00  INFO 13696 --- [bai2] [  restartedMain] c.res.bai2.Session6B2Application  : No active profile set, falling back to 1 default profile: "default"
2026-08-19T16:41:57.764+07:00  INFO 13696 --- [bai2] [  restartedMain] .e.DevToolsPropertyDefaultsPostProcessor : Devtools property defaults active! Set 'spring.devtools.add-properties' to 'false' to disable
2026-08-19T16:41:57.764+07:00  INFO 13696 --- [bai2] [  restartedMain] .e.DevToolsPropertyDefaultsPostProcessor : For additional web related logging consider setting the 'logging.level.web' property to 'DEBUG'
2026-08-19T16:41:58.943+07:00  INFO 13696 --- [bai2] [  restartedMain] o.s.boot.tomcat.TomcatWebServer          : Tomcat initialized with port 8080 (http)
2026-08-19T16:41:58.964+07:00  INFO 13696 --- [bai2] [  restartedMain] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
2026-08-19T16:41:58.965+07:00  INFO 13696 --- [bai2] [  restartedMain] o.apache.catalina.core.StandardEngine    : Starting Servlet engine: [Apache Tomcat/11.0.22]
2026-08-19T16:41:59.023+07:00  INFO 13696 --- [bai2] [  restartedMain] b.w.c.s.WebApplicationContextInitializer : Root WebApplicationContext: initialization completed in 1258 ms
2026-08-19T16:41:59.120+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         : [CoreBanking] Khởi tạo tài khoản mặc định '19036789999' với số dư: 50.000.000 VND
2026-08-19T16:41:59.121+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.config.BankTransferToolConfig      : [SpringAI-Tool] Đang khởi tạo và đăng ký Function Bean: 'bankTransferTool'
2026-08-19T16:42:00.061+07:00  INFO 13696 --- [bai2] [  restartedMain] o.s.boot.tomcat.TomcatWebServer          : Tomcat started on port 8080 (http) with context path '/'
2026-08-19T16:42:00.067+07:00  INFO 13696 --- [bai2] [  restartedMain] c.res.bai2.Session6B2Application  : Started Session6B2Application in 2.779 seconds (process running for 3.233)
2026-08-19T16:42:00.070+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : ================================================================================
2026-08-19T16:42:00.071+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :                  KIỂM TRA & XÁC THỰC SPRING AI FUNCTION BEAN                   
2026-08-19T16:42:00.071+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : ================================================================================
2026-08-19T16:42:00.071+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : >> [1] Kiểm tra đăng ký Bean trong Spring Context:
2026-08-19T16:42:00.071+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    + Tên Bean: 'bankTransferTool'
2026-08-19T16:42:00.071+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    + Tồn tại trong Context: true
2026-08-19T16:42:00.071+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    + Kiểu dữ liệu Bean: com.res.bai2.config.BankTransferToolConfig$$Lambda/0x000000009830c768
2026-08-19T16:42:00.072+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    + Metadata @Description (Cung cấp cho LLM):
2026-08-19T16:42:00.072+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :      "Thực hiện chuyển khoản ngân hàng từ tài khoản nguồn sang tài khoản thụ hưởng qua Core Banking. Tự động kiểm tra số dư khả dụng, trừ tiền và sinh mã giao dịch nếu hợp lệ; hoặc từ chối giao dịch nếu không đủ số dư."
2026-08-19T16:42:00.072+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : --------------------------------------------------------------------------------
2026-08-19T16:42:00.072+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : >> [2] Chạy thử nghiệm Function Tool với các kịch bản thực tế:
2026-08-19T16:42:00.073+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : --------------------------------------------------------------------------------
2026-08-19T16:42:00.073+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : [TEST CASE 1] Chuyển khoản HỢP LỆ & ĐỦ SỐ DƯ (Chuyển 5.000.000 VND)
2026-08-19T16:42:00.074+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.config.BankTransferToolConfig      : [SpringAI-Tool] 'bankTransferTool' được kích hoạt thực thi với tham số đầu vào: TransferRequest(sourceAccount=19036789999, destinationAccount=0987654321, recipientBank=MBBank, recipientName=NGUYEN VAN A, amount=5000000, note=Thanh toan tien thue nha thang 8/2026)
2026-08-19T16:42:00.074+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         : [CoreBanking] Nhận yêu cầu giao dịch chuyển khoản:
2026-08-19T16:42:00.075+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Tài khoản nguồn: 19036789999
2026-08-19T16:42:00.075+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Tài khoản thụ hưởng: 0987654321 (MBBank)
2026-08-19T16:42:00.075+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Người nhận: NGUYEN VAN A
2026-08-19T16:42:00.075+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Số tiền: 5.000.000 VND
2026-08-19T16:42:00.075+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Nội dung: Thanh toan tien thue nha thang 8/2026
2026-08-19T16:42:00.076+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         : [CoreBanking] Giao dịch THÀNH CÔNG! Mã GD: TXNAC33F5FEED, Số dư mới: 45.000.000 VND
2026-08-19T16:42:00.078+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.config.BankTransferToolConfig      : [SpringAI-Tool] 'bankTransferTool' trả về kết quả: TransferResponse(transactionId=TXNAC33F5FEED, status=SUCCESS, message=Chuyển khoản thành công 5.000.000 VND đến tài khoản 0987654321 (MBBank). Số dư còn lại: 45.000.000 VND., sourceAccount=19036789999, destinationAccount=0987654321, amount=5000000, remainingBalance=45000000, timestamp=2026-08-19T16:42:00.075066400)
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : => Kết quả Test Case 1:
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Trạng thái: SUCCESS
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Mã GD: TXNAC33F5FEED
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Thông báo: Chuyển khoản thành công 5.000.000 VND đến tài khoản 0987654321 (MBBank). Số dư còn lại: 45.000.000 VND.
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Số dư còn lại: 45000000 VND
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : --------------------------------------------------------------------------------
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : [TEST CASE 2] Chuyển khoản VƯỢT QUÁ SỐ DƯ (Chuyển 100.000.000 VND)
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.config.BankTransferToolConfig      : [SpringAI-Tool] 'bankTransferTool' được kích hoạt thực thi với tham số đầu vào: TransferRequest(sourceAccount=19036789999, destinationAccount=0123456789, recipientBank=Vietcombank, recipientName=TRAN THI B, amount=100000000, note=Mua xe may moi)
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         : [CoreBanking] Nhận yêu cầu giao dịch chuyển khoản:
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Tài khoản nguồn: 19036789999
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Tài khoản thụ hưởng: 0123456789 (Vietcombank)
2026-08-19T16:42:00.080+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Người nhận: TRAN THI B
2026-08-19T16:42:00.081+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Số tiền: 100.000.000 VND
2026-08-19T16:42:00.081+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Nội dung: Mua xe may moi
2026-08-19T16:42:00.081+07:00  WARN 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         : [CoreBanking] Giao dịch thất bại: Tài khoản '19036789999' không đủ số dư. Hiện có: 45.000.000 VND, Yêu cầu: 100.000.000 VND
2026-08-19T16:42:00.081+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.config.BankTransferToolConfig      : [SpringAI-Tool] 'bankTransferTool' trả về kết quả: TransferResponse(transactionId=null, status=FAILED, message=Giao dịch thất bại: Số dư tài khoản không đủ. Số dư khả dụng: 45.000.000 VND, Số tiền cần chuyển: 100.000.000 VND., sourceAccount=19036789999, destinationAccount=0123456789, amount=100000000, remainingBalance=45000000, timestamp=2026-08-19T16:42:00.081540100)
2026-08-19T16:42:00.081+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : => Kết quả Test Case 2:
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Trạng thái: FAILED
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Mã GD: null
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Thông báo: Giao dịch thất bại: Số dư tài khoản không đủ. Số dư khả dụng: 45.000.000 VND, Số tiền cần chuyển: 100.000.000 VND.
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Số dư khả dụng: 45000000 VND
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : --------------------------------------------------------------------------------
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : [TEST CASE 3] Chuyển khoản với SỐ TIỀN KHÔNG HỢP LỆ (0 VND)
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.config.BankTransferToolConfig      : [SpringAI-Tool] 'bankTransferTool' được kích hoạt thực thi với tham số đầu vào: TransferRequest(sourceAccount=19036789999, destinationAccount=0999888777, recipientBank=Techcombank, recipientName=LE VAN C, amount=0, note=Test giao dịch lỗi)
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         : [CoreBanking] Nhận yêu cầu giao dịch chuyển khoản:
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Tài khoản nguồn: 19036789999
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Tài khoản thụ hưởng: 0999888777 (Techcombank)
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Người nhận: LE VAN C
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Số tiền: 0 VND
2026-08-19T16:42:00.082+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         :   - Nội dung: Test giao dịch lỗi
2026-08-19T16:42:00.083+07:00  WARN 13696 --- [bai2] [  restartedMain] c.r.s.service.CoreBankingService         : [CoreBanking] Giao dịch thất bại: Số tiền chuyển không hợp lệ (0)
2026-08-19T16:42:00.083+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.config.BankTransferToolConfig      : [SpringAI-Tool] 'bankTransferTool' trả về kết quả: TransferResponse(transactionId=null, status=FAILED, message=Giao dịch thất bại: Số tiền chuyển phải lớn hơn 0., sourceAccount=19036789999, destinationAccount=0999888777, amount=0, remainingBalance=45000000, timestamp=2026-08-19T16:42:00.082539300)
2026-08-19T16:42:00.083+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : => Kết quả Test Case 3:
2026-08-19T16:42:00.083+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Trạng thái: FAILED
2026-08-19T16:42:00.083+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          :    Thông báo: Giao dịch thất bại: Số tiền chuyển phải lớn hơn 0.
2026-08-19T16:42:00.083+07:00  INFO 13696 --- [bai2] [  restartedMain] c.r.s.runner.BankToolDemoRunner          : ================================================================================