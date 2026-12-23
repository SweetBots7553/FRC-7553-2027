import time
from networktables import NetworkTablesInstance
from ultralytics import YOLO
import PIL

import cv2


def main() -> None:
    running: bool = True

    nt = NetworkTablesInstance.getDefault()
    nt.setServerTeam(7553)
    nt.startClient("ObjClient")

    data_table = nt.getTable("CameraDataTable")

    model = YOLO("yolov8n.pt")
    cap = cv2.VideoCapture(0)

    while running:

        ret, frame = cap.read()

        if not ret:
            break

        res = model.predict(frame)

        cv2.imshow("hello world", frame)

        time.sleep(1)
