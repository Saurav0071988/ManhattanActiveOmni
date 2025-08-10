excelfile=Wscript.Arguments.Item(0)
timestamp = Wscript.Arguments.Item(1) 
status = Wscript.Arguments.Item(2) 
'ordercount = Wscript.Arguments.Item(3) 
Dim rng 
Dim output
Set objExcel = CreateObject("Excel.Application")
Set objWorkbook = objExcel.Workbooks.Open(excelfile)

UpdateData


objExcel.Quit
Set objWrkSht = Nothing
Set objWorkbook = Nothing
Set objExcel = Nothing
'---------------UpdateData - Updates required data-----------------

Sub UpdateData()

	

    objWorkbook.Sheets(2).Cells(5, 3).Value = timestamp
    objWorkbook.Sheets(2).Cells(5, 4).Value = status
    
	Set rng = objWorkbook.Sheets(1).Range("AB2:AB119")
	output=objExcel.WorksheetFunction.CountA(rng)
	'MsgBox output
    objWorkbook.Sheets(2).Cells(5, 5).Value = output
    objExcel.ActiveWorkbook.Close True
	'objExcel.ActiveWorkbook.Close SaveChanges:=True

End Sub
